package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A118024 Triangle T, read by rows, T(n,k) = T(n-k)*2^(k*(n-k)) such that column 0 of the matrix square of T equals column 0 of T shifted left: [T^2](n,k) = T(n-k+1,0)*2^(k*(n-k)) for n&gt;=k&gt;=0.
 * @author Gregory Morse
 */
public class A118024 extends Triangle {

  /** Construct the sequence. */
  public A118024() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == k) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = k; j < n; ++j) {
      sum = sum.add(get(n - 1, j).multiply(get(j, k)));
    }
    return sum.shiftLeft(k);
  }
}
