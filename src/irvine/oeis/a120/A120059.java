package irvine.oeis.a120;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A120059 Triangle read by rows: T(n,k) is the number of Dyck n-paths (A000108) whose longest pyramid has size k.
 * @author Gregory Morse
 */
public class A120059 extends Triangle {

  protected Z excluded(final Z[] c, final int j, final int k) {
    return j > k ? c[j - k - 1] : Z.ZERO;
  }

  private Z bounded(final int n, final int k) {
    final Z[] c = new Z[n + 1];
    c[0] = Z.ONE;
    for (int j = 1; j <= n; ++j) {
      Z sum = Z.ZERO;
      for (int i = 0; i < j; ++i) {
        sum = sum.add(c[i].multiply(c[j - i - 1]));
      }
      c[j] = sum.subtract(excluded(c, j, k));
    }
    return c[n];
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? (n == 0 ? Z.ONE : Z.ZERO) : bounded(n, k).subtract(bounded(n, k - 1));
  }
}
