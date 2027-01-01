package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A118022 Triangle T, read by rows, such that T^2 = SHIFT-UP(T); i.e., the matrix square of T shifts each column of T up 1 row, dropping the main diagonal consisting of the powers of 2: [T^2](n,k) = T(n+1,k) with T(n,n) = 2^n for n&gt;=k&gt;=0.
 * @author Gregory Morse
 */
public class A118022 extends Triangle {

  /** Construct the sequence. */
  public A118022() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == k) {
      return Z.ONE.shiftLeft(n);
    }
    Z sum = Z.ZERO;
    for (int j = k; j < n; ++j) {
      sum = sum.add(get(n - 1, j).multiply(get(j, k)));
    }
    return sum;
  }
}
