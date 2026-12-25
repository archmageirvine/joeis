package irvine.oeis.base;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.util.Pair;

/**
 * Counts labeled uniform hypergraphs and their connected components.
 * @author Gregory Morse
 */
public final class UniformHypergraphCounts {

  private final Map<Pair<Integer, Integer>, Z> mConnected = new HashMap<>();

  private static Z unrestricted(final int n, final int k) {
    return Z.ONE.shiftLeft(Binomial.binomial(n, k).intValueExact());
  }

  /**
   * Count hypergraphs with no isolated vertices.
   * @param n number of vertices
   * @param k size of every edge
   * @return count
   */
  public Z spanning(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = 0; j <= n; ++j) {
      final Z term = Binomial.binomial(n, j).multiply(unrestricted(j, k));
      sum = ((n - j) & 1) == 0 ? sum.add(term) : sum.subtract(term);
    }
    return sum;
  }

  /**
   * Count connected hypergraphs with no isolated vertices.
   * @param n number of vertices, at least one
   * @param k size of every edge
   * @return count
   */
  public Z connected(final int n, final int k) {
    return n == 1 ? (k == 1 ? Z.ONE : Z.ZERO) : component(n, k);
  }

  private Z component(final int n, final int k) {
    if (n == 1) {
      return unrestricted(n, k);
    }
    if (n < k || k == 1) {
      return Z.ZERO;
    }
    final Pair<Integer, Integer> key = new Pair<>(n, k);
    final Z cached = mConnected.get(key);
    if (cached != null) {
      return cached;
    }
    Z sum = unrestricted(n, k);
    for (int j = 1; j < n; ++j) {
      sum = sum.subtract(Binomial.binomial(n - 1, j - 1).multiply(component(j, k)).multiply(unrestricted(n - j, k)));
    }
    mConnected.put(key, sum);
    return sum;
  }
}
