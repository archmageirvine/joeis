package irvine.oeis.triangle;

import irvine.math.z.Z;

/**
 * Triangles made by convolving two earlier rows with prescribed shifts.
 * @author Gregory Morse
 */
public class PriorRowConvolutionTriangle extends Triangle {
  private final int mShift;

  /**
   * Choose the shift of the second input row.
   * @param shift shift of the row index
   */
  protected PriorRowConvolutionTriangle(final int shift) {
    mShift = shift;
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k <= 1 || k == n) {
      return Z.ONE;
    }
    final int degree = k - (mShift == 0 ? 0 : 1);
    final int rowA = n - k;
    final int rowB = k - mShift;
    Z total = Z.ZERO;
    for (int j = Math.max(degree - rowB, mShift == 2 ? 1 : 0); j <= Math.min(rowA, degree); ++j) {
      total = total.add(get(rowA, j).multiply(get(rowB, degree - j)));
    }
    return total;
  }
}
