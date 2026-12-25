package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A100862 Triangle read by rows: T(n,k) is the number of k-matchings of the corona K'(n) of the complete graph K(n) and the complete graph K(1); in other words, K'(n) is the graph constructed from K(n) by adding for each vertex v a new vertex v' and the edge vv'.
 * @author Gregory Morse
 */
public class A100862 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    return get(n - 1, k).add(Z.valueOf(n).subtract(1).multiply(get(n - 2, k - 1))).add(get(n - 1, k - 1));
  }
}
