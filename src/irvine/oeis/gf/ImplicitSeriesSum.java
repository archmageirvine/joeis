package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.LongFunction;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coefficients of an ordinary or exponential generating function A with constant term 1,
 * where A^r = A^s + Sum_{k&gt;=1} x^d(k) F(k,x,A), r differs from s, and d(k) &gt;= k.
 * @author Gregory Morse
 */
public class ImplicitSeriesSum extends Sequence0 {

  protected static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private final List<Q> mCoefficients = new ArrayList<>();
  private final List<Q> mRight = new ArrayList<>();
  private final List<Series<Q>> mTerms = new ArrayList<>();
  private final Series<Q> mA = coefficientView(mCoefficients);
  private final Series<Q> mRoot;
  private final boolean mExponential;
  private final LongFunction<Q> mDegree;
  private final BiFunction<Long, Series<Q>, Series<Q>> mTerm;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param power positive exponent on the left-hand side
   * @param exponential whether to return factorial-scaled coefficients
   * @param degree degree of the explicit monomial in summand k
   * @param term part of summand k remaining after the explicit monomial is removed
   */
  protected ImplicitSeriesSum(final int power, final boolean exponential, final LongFunction<Q> degree,
                              final BiFunction<Long, Series<Q>, Series<Q>> term) {
    this(power, 0, exponential, degree, term);
  }

  /**
   * Construct the sequence when the zero-index summand is a power of A.
   * @param power positive exponent on the left-hand side
   * @param constantPower exponent of the initial summand, different from power
   * @param exponential whether to return factorial-scaled coefficients
   * @param degree degree of the explicit monomial in summand k
   * @param term part of summand k remaining after the explicit monomial is removed
   */
  protected ImplicitSeriesSum(final int power, final int constantPower, final boolean exponential,
                              final LongFunction<Q> degree, final BiFunction<Long, Series<Q>, Series<Q>> term) {
    mExponential = exponential;
    mDegree = degree;
    mTerm = term;
    final Series<Q> right = coefficientView(mRight);
    if (constantPower == 0) {
      mRight.add(Q.ONE);
      mRoot = power == 1 ? right : SQ.powE(right, new Q(1, power));
    } else {
      mRight.add(Q.ZERO);
      final Q derivative = new Q(power - constantPower);
      final Series<Q> u = SQ.add(SQ.one(), SQ.x());
      final Series<Q> p = SQ.subtract(SQ.pow(u, power), SQ.pow(u, constantPower));
      final Series<Q> reverted = SQ.reversion(SQ.divide(p, derivative));
      // Reverting a polynomial can produce an infinite series.
      final Series<Q> inverse = new AbstractInfiniteSeries<>() {
        @Override
        public Q coeff(final long n) {
          return reverted.coeff(n);
        }
      };
      mRoot = SQ.add(SQ.one(), SQ.substitute(inverse, SQ.divide(right, derivative)));
    }
    mTerms.add(SQ.one());
  }

  private static Series<Q> coefficientView(final List<Q> coefficients) {
    return new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return n < 0 ? Q.ZERO : coefficients.get(Math.toIntExact(n));
      }
    };
  }

  protected static Z exact(final Q q) {
    if (!q.isInteger()) {
      throw new ArithmeticException("Expected an integer: " + q);
    }
    return q.num();
  }

  @Override
  public Z next() {
    final int n = ++mN;
    if (n == 0) {
      mCoefficients.add(Q.ONE);
      return Z.ONE;
    }
    Q rhs = Q.ZERO;
    mTerms.add(null);
    for (int k = 1; k <= n; ++k) {
      final Z d = exact(mDegree.apply(k));
      if (d.compareTo(k) < 0) {
        throw new IllegalArgumentException("The summand degree must be at least its index");
      }
      if (d.compareTo(n) <= 0) {
        Series<Q> f = mTerms.get(k);
        if (f == null) {
          f = mTerm.apply((long) k, mA);
          mTerms.set(k, f);
        }
        rhs = rhs.add(f.coeff(n - d.longValueExact()));
      }
    }
    mRight.add(rhs);
    final Q a = mRoot.coeff(n);
    mCoefficients.add(a);
    return exact(mExponential ? a.multiply(Functions.FACTORIAL.z(n)) : a);
  }
}
