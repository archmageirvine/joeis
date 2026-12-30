package irvine.oeis.a097;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A097712 Lower triangular matrix T, read by rows, such that T(n,0) = 1 and T(n,k) = T(n-1,k) + T^2(n-1,k-1) for k&gt;0, where T^2 is the matrix square of T.
 * @author Gregory Morse
 */
public class A097712 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0 || k == n) {
      return Z.ONE;
    }
    Z sum = get(n - 1, k);
    for (int j = k - 1; j < n; ++j) {
      sum = sum.add(get(n - 1, j).multiply(get(j, k - 1)));
    }
    return sum;
  }
}
