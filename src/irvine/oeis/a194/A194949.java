package irvine.oeis.a194;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A194949 Symmetric triangle T, read by rows, where the matrix product of T and T transpose yields a square array which, when read by antidiagonals, equals this triangle read by rows.
 * @author Gregory Morse
 */
public class A194949 extends Triangle {

  /** Construct the sequence. */
  public A194949() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    if (k == 0 || k == n) {
      for (int j = 0; j < n; ++j) {
        sum = sum.add(get(n - 1, j));
      }
    } else {
      for (int j = 0; j <= Math.min(k, n - k); ++j) {
        sum = sum.add(get(n - k, j).multiply(get(k, j)));
      }
    }
    return sum;
  }
}
