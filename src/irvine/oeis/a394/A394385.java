package irvine.oeis.a394;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A394385 Triangle read by rows: T(n,k) is the number of ordered rooted trees with node weights summing to n that have k leaf nodes; where the root has weight 0 and non-root nodes have positive integer weights.
 * @author Gregory Morse
 */
public class A394385 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int j = k; j <= n; ++j) {
      final Z trees = Binomial.binomial(j, k).multiply(Binomial.binomial(j, k - 1)).divide(j);
      sum = sum.add(trees.multiply(Binomial.binomial(n - 1, j - 1)));
    }
    return sum;
  }
}
