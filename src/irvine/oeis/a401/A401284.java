package irvine.oeis.a401;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A401284 Triangle read by rows: T(n,k) is the number of nonisomorphic n X k binary matrices with all column sums 2 and row sums at most 2, under row and column permutations.
 * @author Gregory Morse
 */
public class A401284 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return Z.ONE;
    }
    if (n == k) {
      // Only cycles remain. Parallel edges allow a cycle of length two.
      return Functions.PARTITIONS.z(n).subtract(Functions.PARTITIONS.z(n - 1));
    }
    // Either remove an isolated vertex or shorten all n-k paths by one.
    return get(n - 1, k).add(get(k, 2 * k - n));
  }
}
