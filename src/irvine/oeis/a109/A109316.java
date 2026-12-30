package irvine.oeis.a109;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A109316 Triangle T, read by rows, where T(n,k) = [T^2](n-1,k) + [T^2](n-2,k-1) (n&gt;k&gt;0), with T(n,0) = [T^2](n-1,0) (n&gt;0) and T(n,n) = 1 (n&gt;=0), where T^2 is the matrix square of T.
 * @author Gregory Morse
 */
public class A109316 extends Triangle {

  private Z square(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = k; j <= n; ++j) {
      sum = sum.add(get(n, j).multiply(get(j, k)));
    }
    return sum;
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == n) {
      return Z.ONE;
    }
    final Z t = square(n - 1, k);
    return k == 0 ? t : t.add(square(n - 2, k - 1));
  }
}
