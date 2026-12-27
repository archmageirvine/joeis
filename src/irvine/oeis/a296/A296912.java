package irvine.oeis.a296;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A296912 List of coefficients of chromatic polynomial of Petersen graph, highest order terms first.
 * @author Georg Fischer, Gregory Morse
 */
public class A296912 extends FiniteSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  // Count partitions into k independent sets. Fix one vertex and
  // enumerate all independent sets containing it as the first block.
  private static long[] count(final long[][] cache, final int[] adj, final int mask) {
    if (cache[mask] == null) {
      final long[] counts = new long[Integer.bitCount(mask) + 1];
      final int rest = mask & (mask - 1);
      final int v = Integer.numberOfTrailingZeros(mask);
      extend(cache, adj, rest, rest & ~adj[v], counts);
      cache[mask] = counts;
    }
    return cache[mask];
  }

  private static void extend(final long[][] cache, final int[] adj, final int rest, final int candidates, final long[] counts) {
    final long[] row = count(cache, adj, rest);
    for (int k = 0; k < row.length; ++k) {
      counts[k + 1] += row[k];
    }
    for (int m = candidates; m != 0; m &= m - 1) {
      final int v = Integer.numberOfTrailingZeros(m);
      extend(cache, adj, rest ^ (1 << v), m & (m - 1) & ~adj[v], counts);
    }
  }

  A296912(final Graph graph, final int remove, final boolean reflect) {
    super(1, FINITE, new Z[0]);
    final int[] adj = new int[graph.order()];
    for (int v = 0; v < adj.length; ++v) {
      for (int u = 0; u < adj.length; ++u) {
        if (graph.isAdjacent(v, u)) {
          adj[v] |= 1 << u;
        }
      }
    }
    final long[][] cache = new long[1 << adj.length][];
    cache[0] = new long[] {1};
    final long[] counts = count(cache, adj, cache.length - 1);
    // Each partition contributes the falling factorial (x)_k.
    // Divide out (x)_remove by stopping the expansion early.
    Polynomial<Z> p = RING.zero();
    for (int k = graph.order(); k >= remove; --k) {
      p = RING.add(RING.multiply(p, Polynomial.create(-k, 1)), Polynomial.create(counts[k]));
    }
    if (reflect) {
      // A296918 uses -Q(1-x) for the dodecahedron, Q(x) = P(x)/(x*(x-1)*(x-2)).
      p = RING.negate(RING.substitute(p, RING.oneMinusXToTheN(1), p.degree()));
    }
    for (int k = p.degree(); k >= 0; --k) {
      add(p.coeff(k));
    }
  }

  /** Construct the sequence. */
  public A296912() {
    this(GraphFactory.petersen(5, 2), 0, false);
  }
}
