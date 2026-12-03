package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A117418 Triangle whose odd and even columns respectively come from its square and a shifted product.
 * @author Gregory Morse
 */
public class A117418 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0 || k == n) {
      return Z.ONE;
    }
    final int c = k / 2;
    final boolean odd = (k & 1) == 1;
    final int r = n - c - (odd ? 1 : 0);
    Z sum = Z.ZERO;
    for (int j = c; j <= r; ++j) {
      sum = sum.add(get(r, j).multiply(odd ? get(j, c) : get(j - 1, c - 1)));
    }
    return sum;
  }
}
