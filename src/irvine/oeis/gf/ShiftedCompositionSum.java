package irvine.oeis.gf;

import irvine.math.z.Z;

/**
 * Coefficients of A(x) = x + Sum_{k&gt;=1} (1+c*k)*x^k*A_k(x), with A_k the k-th iterate.
 * @author Gregory Morse
 */
public class ShiftedCompositionSum extends CompositionEquation {

  private final int mWeightStep;

  protected ShiftedCompositionSum(final int weightStep) {
    super(1, 1, 1, -1, false, 1);
    mWeightStep = weightStep;
  }

  @Override
  protected Z determine(final int n) {
    Z result = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      result = result.add(coefficient(k, n - k).multiply(1L + (long) mWeightStep * k));
    }
    return result;
  }

  /**
   * Return the coefficient of degree n in the k-th shifted iterate.
   * @param n degree
   * @param k iteration and shift
   * @return the coefficient
   */
  public Z shiftedCoefficient(final int n, final int k) {
    if (n <= k) {
      return Z.ZERO;
    }
    ensureDegree(n);
    return coefficient(k, n - k);
  }
}
