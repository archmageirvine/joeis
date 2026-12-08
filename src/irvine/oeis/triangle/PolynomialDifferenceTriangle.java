package irvine.oeis.triangle;

import irvine.math.z.Z;

/**
 * Initial forward differences of polynomial families satisfying a
 * common second-order recurrence.
 * @author Gregory Morse
 */
public class PolynomialDifferenceTriangle extends Triangle {

  /** Polynomial families, with P_1(x)=x+shift in the Newton basis variable. */
  public enum Family {
    /** Fibonacci polynomials at successive positive integers. */
    FIBONACCI(1, 1, 1, true),
    /** Lucas polynomials at successive positive integers, starting with 1. */
    LUCAS(1, 2, 1, true),
    /** Shifted Pell polynomials. */
    PELL(2, 1, 1, true),
    /** Lucas recurrence with the variable increased by one. */
    SHIFTED_LUCAS(2, 2, 1, true),
    /** Even-index Lucas polynomials evaluated at square roots. */
    EVEN_LUCAS(3, 2, 2, false);

    private final int mShift;
    private final int mConstant;
    private final int mFirstTerm;
    private final boolean mPlus;

    Family(final int shift, final int constant, final int firstTerm, final boolean plus) {
      mShift = shift;
      mConstant = constant;
      mFirstTerm = firstTerm;
      mPlus = plus;
    }
  }

  private final Family mFamily;

  /**
   * Construct the finite-difference triangle of a polynomial family.
   * @param offset sequence offset
   * @param family the polynomial family
   */
  public PolynomialDifferenceTriangle(final int offset, final Family family) {
    super(offset);
    mFamily = family;
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.valueOf(mFamily.mFirstTerm);
    }
    if (n == 1) {
      return k == 0 ? Z.valueOf(mFamily.mShift) : Z.ONE;
    }
    // Multiplication by x sends binomial(x,k) to k*binomial(x,k) + (k+1)*binomial(x,k+1).
    final Z linear = get(n - 1, k).multiply(k + mFamily.mShift).add(get(n - 1, k - 1).multiply(k));
    final Z earlier = n == 2 && k == 0 ? Z.valueOf(mFamily.mConstant) : get(n - 2, k);
    return linear.signedAdd(mFamily.mPlus, earlier);
  }
}
