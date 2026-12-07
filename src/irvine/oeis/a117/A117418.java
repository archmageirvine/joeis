package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A117418 Triangle T, read by rows, such that column 2k+1 of T equals column k of T^2 and column 2k of T equals column k of T*R: [T^2](n+k,k) = T(n+2k+1,2k+1) and [T*R](n+k,k) = T(n+2k,2k) for n&gt;=0, k&gt;=0, where R = SHIFT_RIGHT(T).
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
