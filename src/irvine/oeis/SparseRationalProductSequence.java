package irvine.oeis;

import java.util.Arrays;
import java.util.function.IntToLongFunction;

import irvine.math.z.Z;

/**
 * Coefficients of an infinite product of sparse rational factors.
 * @author Gregory Morse
 */
public class SparseRationalProductSequence extends AbstractSequence {

  /** A nonconstant monomial depending on the factor index. */
  protected static final class Term {
    private final IntToLongFunction mDegree;
    private final IntToLongFunction mCoefficient;

    /**
     * Define a monomial with a linear degree and a constant coefficient.
     * @param slope degree multiplier
     * @param shift degree shift
     * @param coefficient coefficient
     */
    public Term(final int slope, final int shift, final long coefficient) {
      this(k -> (long) slope * k + shift, k -> coefficient);
    }

    /**
     * Define a monomial with linear degree and coefficient.
     * @param slope degree multiplier
     * @param shift degree shift
     * @param coefficientSlope coefficient multiplier
     * @param coefficientShift coefficient shift
     */
    public Term(final int slope, final int shift, final int coefficientSlope, final int coefficientShift) {
      this(k -> (long) slope * k + shift, k -> (long) coefficientSlope * k + coefficientShift);
    }

    /**
     * Define a monomial from functions of the factor index.
     * @param degree positive degree
     * @param coefficient coefficient
     */
    public Term(final IntToLongFunction degree, final IntToLongFunction coefficient) {
      mDegree = degree;
      mCoefficient = coefficient;
    }
  }

  private static final class Factor {
    private final int[] mDegrees;
    private final long[] mCoefficients;
    private final int mFirst;

    private Factor(final Term[] terms, final int k, final int limit) {
      mDegrees = new int[terms.length];
      mCoefficients = new long[terms.length];
      int first = limit + 1;
      for (int j = 0; j < terms.length; ++j) {
        final long d = terms[j].mDegree.applyAsLong(k);
        if (d <= 0) {
          throw new IllegalArgumentException("Expected a positive monomial degree");
        }
        mDegrees[j] = (int) Math.min(d, limit + 1L);
        mCoefficients[j] = terms[j].mCoefficient.applyAsLong(k);
        if (mCoefficients[j] != 0) {
          first = Math.min(first, mDegrees[j]);
        }
      }
      mFirst = first;
    }
  }

  private final Term[] mNumerator;
  private final Term[] mDenominator;
  private int mN;
  private Z[] mCoefficients = {};

  /**
   * Define the factor as a fixed rational function evaluated at x^k.
   * @param offset sequence offset
   * @param numerator nonconstant coefficients of numerator
   * @param denominator nonconstant coefficients of denominator
   */
  protected SparseRationalProductSequence(final int offset, final int[] numerator, final int[] denominator) {
    this(offset, dilate(numerator), dilate(denominator));
  }

  /**
   * Define a rational factor at each positive index k.
   * Both polynomials have constant term 1; their difference has order at least k.
   * @param offset sequence offset
   * @param numerator monomials of numerator
   * @param denominator monomials of denominator
   */
  protected SparseRationalProductSequence(final int offset, final Term[] numerator, final Term[] denominator) {
    super(offset);
    mN = offset - 1;
    mNumerator = numerator.clone();
    mDenominator = denominator.clone();
  }

  private static Term[] dilate(final int[] poly) {
    final Term[] terms = new Term[poly.length];
    int count = 0;
    for (int j = 0; j < poly.length; ++j) {
      if (poly[j] != 0) {
        terms[count++] = new Term(j + 1, 0, poly[j]);
      }
    }
    return Arrays.copyOf(terms, count);
  }

  private static Z addScaled(final Z sum, final Z coeff, final long scale) {
    if (coeff.isZero() || scale == 0) {
      return sum;
    }
    return scale == 1 ? sum.add(coeff) : scale == -1 ? sum.subtract(coeff) : sum.add(coeff.multiply(scale));
  }

  private static void multiply(final Z[] a, final Factor f) {
    // Descend so each right-hand coefficient still belongs to the old polynomial.
    for (int j = a.length - 1; j >= f.mFirst; --j) {
      Z s = a[j];
      for (int i = 0; i < f.mDegrees.length; ++i) {
        final int d = f.mDegrees[i];
        if (d <= j) {
          s = addScaled(s, a[j - d], f.mCoefficients[i]);
        }
      }
      a[j] = s;
    }
  }

  private static void divide(final Z[] a, final Factor f) {
    // Ascend to use the already computed lower degrees of the quotient.
    for (int j = f.mFirst; j < a.length; ++j) {
      Z s = a[j];
      for (int i = 0; i < f.mDegrees.length; ++i) {
        final int d = f.mDegrees[i];
        if (d <= j) {
          s = addScaled(s, a[j - d], -f.mCoefficients[i]);
        }
      }
      a[j] = s;
    }
  }

  private Z[] compute(final int limit) {
    final Z[] a = new Z[limit + 1];
    Arrays.fill(a, Z.ZERO);
    a[0] = Z.ONE;
    for (int k = 1; k <= limit; ++k) {
      multiply(a, new Factor(mNumerator, k, limit));
      divide(a, new Factor(mDenominator, k, limit));
    }
    return a;
  }

  @Override
  public Z next() {
    if (++mN >= mCoefficients.length) {
      final int old = mCoefficients.length;
      mCoefficients = compute(Math.max(mN, Math.addExact(old, old / 3)));
    }
    return mCoefficients[mN];
  }
}
