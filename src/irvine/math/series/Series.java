package irvine.math.series;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.QUtils;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;

/**
 * General interface for representing a formal power series.
 * A series is able to produce coefficients on demand.
 * @param <E> underlying element type
 * @author Sean A. Irvine
 */
public interface Series<E> {

  /**
   * Create a finite integer series from a list of coefficients.
   * @param coeffs coefficients
   * @return series
   */
  static Series<Z> create(final long... coeffs) {
    return new Series<>() {

      @Override
      public Z coeff(final long n) {
        return n < coeffs.length ? Z.valueOf(coeffs[(int) n]) : Z.ZERO;
      }

      @Override
      public long bound() {
        return coeffs.length - 1;
      }
    };
  }

  /**
   * Create a finite integer series from a list of coefficients.
   * @param coeffs coefficients
   * @return series
   */
  static Series<Z> create(final Z... coeffs) {
    return new Series<>() {

      @Override
      public Z coeff(final long n) {
        return n < coeffs.length ? coeffs[(int) n] : Z.ZERO;
      }

      @Override
      public long bound() {
        return coeffs.length - 1;
      }
    };
  }

  /**
   * Create a finite rational series from a list of coefficients.
   * @param coeffs coefficients
   * @return series
   */
  static Series<Q> create(final List<Q> coeffs) {
    return new Series<>() {

      @Override
      public Q coeff(final long n) {
        return n < coeffs.size() ? coeffs.get((int) n) : Q.ZERO;
      }

      @Override
      public long bound() {
        return coeffs.size() - 1;
      }
    };
  }

  /**
   * Create a finite rational series from a string polynomial.
   * @param polynomial string representation of the polynomial
   * @return series
   */
  static Series<Q> create(final String polynomial) {
    return create(QUtils.parsePolynomial(polynomial));
  }

  /**
   * Convert an integer series to a rational series.
   * @param series integer series
   * @return rational series
   */
  static Series<Q> toQ(final Series<Z> series) {
    return new Series<>() {
      @Override
      public Q coeff(final long n) {
        return new Q(series.coeff(n));
      }

      @Override
      public long bound() {
        return series.bound();
      }
    };
  }

  /**
   * Convert a rational series to an integer series.
   * Terms are simply truncated to integers.
   * @param series rational series
   * @return integer series
   */
  static Series<Z> toZ(final Series<Q> series) {
    return new Series<>() {
      @Override
      public Z coeff(final long n) {
        return series.coeff(n).toZ();
      }

      @Override
      public long bound() {
        return series.bound();
      }
    };
  }

  /**
   * Create a series backed by a directly accessible sequence.
   * @param sequence underlying sequence
   * @return series based on sequence
   */
  static Series<Q> create(final DirectSequence sequence) {
    return new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return new Q(sequence.a(n));
      }
    };
  }

  /**
   * Create a series backed by a directly accessible sequence.
   * @param sequence underlying sequence
   * @return series based on sequence
   */
  static Series<Q> createEgf(final DirectSequence sequence) {
    return new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return new Q(sequence.a(n), Functions.FACTORIAL.z(n));
      }
    };
  }

  /**
   * Create a series backed by a sequence.
   * The offset of the underlying sequence is not considered.
   * @param sequence underlying sequence
   * @return series based on sequence
   */
  static Series<Q> create(final Sequence sequence) {
    final List<Z> seq = new ArrayList<>();
    return new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        while (seq.size() <= n) {
          seq.add(sequence.next());
        }
        return new Q(seq.get(Math.toIntExact(n)));
      }
    };
  }

  /**
   * Create a series backed by a sequence.
   * The offset of the underlying sequence is not considered.
   * @param sequence underlying sequence
   * @return series based on sequence
   */
  static Series<Q> createEgf(final Sequence sequence) {
    final List<Z> seq = new ArrayList<>();
    return new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        while (seq.size() <= n) {
          seq.add(sequence.next());
        }
        return new Q(seq.get(Math.toIntExact(n)), Functions.FACTORIAL.z(n));
      }
    };
  }

  /**
   * Create a proxy where the series itself is set afterward.
   * @return the proxy series
   */
  static ProxySeries<Q> createProxy() {
    return new ProxySeries<>();
  }

  /**
   * Return a coefficient of the series.
   * @param n coefficient index
   * @return the coefficient
   */
  E coeff(final long n);

  /**
   * Return an upper bound on the maximum nonzero term of the series.
   * Most users should ignore this method, it is only relevant for the
   * construction of series.
   * The value <code>Long.MAX_VALUE</code> corresponds to an
   * infinite series.
   * It is always safe to use <code>Long.MAX_VALUE</code> for this
   * value, but a smaller value can lead to more efficient computation.
   * @return upper bound on nonzero terms
   */
  long bound();

  /**
   * Substitute a value into a term expression.
   * @param term term expression
   * @param k value
   * @return k in term replaced by the value k
   */
  private static String substitute(final String term, final long k) {
    // the k+1 case below is ugly and should be handled in SeriesParser
    return term.replace("k!", Functions.FACTORIAL.z(k).toString()).replace("k", String.valueOf(k));
  }

  /**
   * Construct the series <code>Sum_{k>=mink} term</code>, where <code>term</code> is some
   * series expression with parameter k (e.g. <code>"1+x^k"</code>).
   * @param term term expression
   * @param minK starting index of the sum
   * @param termsConstraint constraint on number of terms required in the sum for coefficient n
   * @return rational series
   */
  static Series<Q> createSum(final String term, final long minK, Function<Long, Long> termsConstraint) {
    return new AbstractInfiniteSeries<>() {
      private Series<Q> mSum = SeriesRing.SQ.zero();
      private long mK = minK;

      @Override
      public Q coeff(final long n) {
        while (termsConstraint.apply(n) >= mK) {
          final Series<Q> t = SeriesParser.parse(substitute(term, mK));
          mSum = SeriesRing.SQ.add(mSum, t);
          ++mK;
        }
        return mSum.coeff(n);
      }
    };
  }

  /**
   * Construct the series <code>Sum_{k>=mink} term</code>, where <code>term</code> is some
   * series expression with parameter k (e.g. <code>"1+x^k"</code>).
   * @param term term expression
   * @param minK starting index of the sum
   * @return rational series
   */
  static Series<Q> createSum(final String term, final long minK) {
    return createSum(term, minK, k -> k);
  }

  /**
   * Construct the series <code>Product_{k>=mink} term</code>, where <code>term</code> is some
   * series expression with parameter k (e.g. <code>"1+x^k"</code>).
   * @param term term expression
   * @param minK starting index of the sum
   * @param termsConstraint constraint on number of terms required in the sum for coefficient n
   * @return rational series
   */
  static Series<Q> createProduct(final String term, final long minK, Function<Long, Long> termsConstraint) {
    return new AbstractInfiniteSeries<>() {
      private Series<Q> mProd = SeriesRing.SQ.one();
      private long mK = minK;

      @Override
      public Q coeff(final long n) {
        while (termsConstraint.apply(n) >= mK) {
          final Series<Q> t = SeriesParser.parse(substitute(term, mK));
          mProd = SeriesRing.SQ.multiply(mProd, t);
          ++mK;
        }
        return mProd.coeff(n);
      }
    };
  }

  /**
   * Construct the series <code>Product_{k>=mink} term</code>, where <code>term</code> is some
   * series expression with parameter k (e.g. <code>"1+x^k"</code>).
   * @param term term expression
   * @param minK starting index of the sum
   * @return rational series
   */
  static Series<Q> createProduct(final String term, final long minK) {
    return createProduct(term, minK, k -> k);
  }
}
