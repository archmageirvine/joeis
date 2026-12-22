package irvine.oeis.triangle;

import irvine.math.z.Z;

/**
 * Numerator coefficients under repeated application of the Euler differential operator.
 * @author Gregory Morse
 */
public class EulerOperatorRows extends Triangle {

  private final int mMiddle;

  /**
   * Construct the sequence.
   * @param middle coefficient of x in the degree-two seed polynomial
   */
  protected EulerOperatorRows(final int middle) {
    setOffset(1);
    mMiddle = middle;
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0 || k == n) {
      return Z.ONE;
    }
    if (n == 2) {
      return Z.valueOf(mMiddle);
    }
    return get(n - 1, k).multiply(k + 1L).add(get(n - 1, k - 1).multiply(n + 1L - k));
  }
}
