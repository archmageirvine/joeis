package irvine.oeis.a097;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A097710 Lower triangular matrix T, read by rows, such that row (n) is formed from the sums of adjacent terms in row (n-1) of the matrix square T^2, with T(0,0)=1.
 * @author Gregory Morse
 */
public class A097710 extends Triangle {

  /** Construct the sequence. */
  public A097710() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == k) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = Math.max(0, k - 1); j < n; ++j) {
      final Z left = k == 0 ? Z.ZERO : get(j, k - 1);
      sum = sum.add(get(n - 1, j).multiply(j < k ? left : left.add(get(j, k))));
    }
    return sum;
  }
}
