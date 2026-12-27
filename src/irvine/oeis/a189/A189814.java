package irvine.oeis.a189;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A189814 T(n,k)=Number of right triangles on a (n+1)X(k+1) grid.
 * @author Gregory Morse
 */
public class A189814 extends LambdaArray {

  // Choose the leg pointing into the first quadrant, then its perpendicular.
  private static Z count(final int n, final int k) {
    Z sum = Z.ZERO;
    for (long x = 1; x <= n; ++x) {
      for (long y = 0; y <= k; ++y) {
        final long g = Functions.GCD.l(x, y);
        final long dx = y / g;
        final long dy = x / g;
        for (long u = dx, v = dy; x + u <= n && v <= k; u += dx, v += dy) {
          sum = sum.add((n + 1L - x - u) * (k + 1L - Math.max(y, v)));
        }
        for (long u = dx, v = dy; u <= n && y + v <= k; u += dx, v += dy) {
          sum = sum.add((n + 1L - Math.max(x, u)) * (k + 1L - y - v));
        }
      }
    }
    return sum.multiply2();
  }

  /** Construct the sequence. */
  public A189814() {
    super(1, 1, 1, 1, A189814::count);
  }
}
