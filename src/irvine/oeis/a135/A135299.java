package irvine.oeis.a135;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A135299 Pascal's triangle, but the last element of the row is the sum of all the previous terms.
 * @author Gregory Morse
 */
public class A135299 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.valueOf(1);
    }
    if (k == n) {
      return new Q(Z.valueOf(4).pow(n), 2).toZ();
    }
    return get(n - 1, k - 1).add(get(n - 1, k));
  }
}
