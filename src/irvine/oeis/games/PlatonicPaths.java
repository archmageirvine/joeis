package irvine.oeis.games;

import java.util.Arrays;

import irvine.oeis.FiniteSequence;

/**
 * Simple cycles and Hamiltonian paths on the Platonic graphs.
 * @author Gregory Morse
 */
public class PlatonicPaths extends FiniteSequence {

  /** Statistics across the five graphs. */
  protected enum Statistic { CYCLES, DIRECTED_HAMILTONIAN_CYCLES, DIRECTED_HAMILTONIAN_PATHS }

  private static final int[][] GRAPHS = {PlatonicGraphs.TETRAHEDRON, PlatonicGraphs.CUBE, PlatonicGraphs.OCTAHEDRON, PlatonicGraphs.DODECAHEDRON, PlatonicGraphs.ICOSAHEDRON};

  private static long paths(final int[] adj, final int v, final int used, final long[] cycles) {
    final int size = Integer.bitCount(used);
    if (size >= 3 && (adj[v] & 1) != 0) {
      ++cycles[size];
    }
    if (size == adj.length) {
      return 1;
    }
    long count = 0;
    for (int t = adj[v] & ~used; t != 0; t &= t - 1) {
      count += paths(adj, Integer.numberOfTrailingZeros(t), used | Integer.lowestOneBit(t), cycles);
    }
    return count;
  }

  private static long[] cycles(final int[] adj) {
    final long[] counts = new long[adj.length + 1];
    paths(adj, 0, 1, counts);
    // By vertex transitivity, each undirected k-cycle has 2k rooted traversals.
    for (int k = 3; k < counts.length; ++k) {
      counts[k] = counts[k] * adj.length / (2 * k);
    }
    return counts;
  }

  private static long count(final int[] adj, final Statistic statistic) {
    switch (statistic) {
      case DIRECTED_HAMILTONIAN_PATHS:
        return adj.length * paths(adj, 0, 1, new long[adj.length + 1]);
      case DIRECTED_HAMILTONIAN_CYCLES:
        return 2 * cycles(adj)[adj.length];
      default:
        return Arrays.stream(cycles(adj)).sum();
    }
  }

  /** Construct the sequence of counts over the Platonic graphs. */
  protected PlatonicPaths(final Statistic statistic) {
    super(1, FINITE, Arrays.stream(GRAPHS).mapToLong(adj -> count(adj, statistic)).toArray());
  }

  /** Construct cycle counts by length for a given number of vertices. */
  protected PlatonicPaths(final int girth, final int vertices) {
    super(girth, FINITE, Arrays.copyOfRange(cycles(Arrays.stream(GRAPHS).filter(g -> g.length == vertices).findFirst().orElseThrow()), girth, vertices + 1));
  }
}
