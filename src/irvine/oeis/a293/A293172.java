package irvine.oeis.a293;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A293172 Triangle read by rows: T(n,k) = number of colored weighted Motzkin paths ending at (n,k).
 * @author Gregory Morse
 */
public class A293172 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return n == k ? Z.ONE : get(n - 1, k - 1).add(get(n - 1, k).multiply(k == 0 ? 6 : 4)).add(get(n - 1, k + 1).multiply(4));
  }
}
