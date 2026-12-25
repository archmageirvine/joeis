package irvine.oeis.triangle;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts ordered rooted trees with a bound on their maximum outdegree.
 * @author Gregory Morse
 */
public final class PlaneTreeDegreeCounts {
  private PlaneTreeDegreeCounts() { }

  /**
   * Count ordered rooted trees by the cycle lemma and inclusion-exclusion.
   * @param n number of edges
   * @param k maximum permitted outdegree
   * @return count of trees
   */
  public static Z atMost(final int n, final int k) {
    if (k < 0) {
      return Z.ZERO;
    }
    Z total = Z.ZERO;
    final long stride = k + 1L;
    for (int j = 0; j <= n / stride; ++j) {
      final Z value = Binomial.binomial(n + 1L, j).multiply(Binomial.binomial(2L * n - j * stride, n));
      total = (j & 1) == 0 ? total.add(value) : total.subtract(value);
    }
    return total.divide(n + 1L);
  }

  /**
   * Count ordered rooted trees with maximum degree exactly k.
   * @param n number of edges
   * @param k maximum outdegree
   * @return count of trees
   */
  public static Z exactly(final int n, final int k) {
    return atMost(n, k).subtract(atMost(n, k - 1));
  }
}
