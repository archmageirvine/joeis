package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A336667 Triangular array read by rows. T(n,k) is the number of closed walks of length 2n along the edges of a cube based at vertex v that return to v exactly k times, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A336667 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.ZERO;
    }
    return get(n - 1, k).multiply(7).add(get(n - 1, k - 1).multiply(3)).subtract(get(n - 2, k - 1).multiply(9));
  }
}
