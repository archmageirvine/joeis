package irvine.oeis.triangle;

import irvine.math.z.Z;

/**
 * Convolution triangles whose first column is defined by a previous row.
 * @author Gregory Morse
 */
public class CompositionalConvolutionTriangle extends Triangle {
  private final boolean mShift;

  /**
   * Choose the first-column recurrence.
   * @param shift true to use odd weights in the first column
   */
  protected CompositionalConvolutionTriangle(final boolean shift) {
    mShift = shift;
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == k) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    if (k == 0) {
      for (int j = 0; j < n; ++j) {
        final Z weight = mShift ? Z.valueOf(2L * j + 1) : get(j, 0);
        total = total.add(weight.multiply(get(n - 1, j)));
      }
    } else {
      for (int j = 0; j <= n - k; ++j) {
        total = total.add(get(j + (mShift ? 1 : 0), 0).multiply(get(n - 1 - j, k - 1)));
      }
    }
    return total;
  }
}
