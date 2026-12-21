package irvine.oeis.a368;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a144.A144228;

/**
 * A368924 Triangle read by rows where T(n,k) is the number of labeled loop-graphs on n vertices with k loops and n-k non-loops such that it is possible to choose a different vertex from each edge.
 * @author Gregory Morse
 */
public class A368924 extends A144228 {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    // The component of vertex 1 is a rooted tree with a loop, or is unicyclic without loops.
    Z sum = Z.ZERO;
    for (int j = 1; j <= n - k + 1 && j <= n; ++j) {
      final Z ways = Z.valueOf(j).pow(j - 1).multiply(get(n - j, k - 1)).add(cycles(j).multiply(get(n - j, k)));
      sum = sum.add(Binomial.binomial(n - 1, j - 1).multiply(ways));
    }
    return sum;
  }
}
