package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A144163 Triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows: T(n,k) = number of simple graphs on n labeled nodes with k edges where each maximally connected subgraph is either a tree or a cycle.
 * @author Gregory Morse
 */
public class A144163 extends Triangle {

  protected Z trees(final int n) {
    return n == 1 ? Z.ONE : Z.valueOf(n).pow(n - 2);
  }

  protected Z cycles(final int n) {
    return n < 3 ? Z.ZERO : Functions.FACTORIAL.z(n - 1).divide2();
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    // Choose the component of vertex 1; a tree on j vertices has j-1 edges.
    Z sum = Z.ZERO;
    for (int j = 1; j <= Math.min(n, k + 1); ++j) {
      final Z ways = trees(j).multiply(get(n - j, k - j + 1)).add(cycles(j).multiply(get(n - j, k - j)));
      sum = sum.add(Binomial.binomial(n - 1, j - 1).multiply(ways));
    }
    return sum;
  }
}
