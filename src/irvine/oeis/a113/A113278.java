package irvine.oeis.a113;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A113278 Triangle T, read by rows, such that the matrix square, T^2, forms a simple 2-diagonal triangle where [T^2](n,n) = 1 and [T^2](n+1,n) = 2*(n+1) for n&gt;=0.
 * @author Gregory Morse
 */
public class A113278 extends Triangle {

  /** Construct the sequence. */
  public A113278() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == k) {
      return Z.ONE;
    }
    return k + 1 == n ? Z.valueOf(n) : get(n - 1, k).multiply(n).multiply(3L - 2L * (n - k)).divide(n - k);
  }
}
