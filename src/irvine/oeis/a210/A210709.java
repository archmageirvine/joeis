package irvine.oeis.a210;

import java.util.HashSet;
import java.util.Set;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.graph.GraphUtils;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A210709 Number of trivalent connected simple graphs with 2n nodes and girth at least 9.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A210709 extends LambdaSequence {

  // By Brinkmann, McKay and Saager (1995), no smaller (3,9)-cage
  // exists. Girth >= 10 requires at least 62 vertices by the Moore bound.
  private static final int ORDER = 58;

  // Search seeds from Hamilton cycles of cages (Coolsaet, D'hondt
  // and Goedgebeur, House of Graphs 2.0, https://houseofgraphs.org).
  // Each row prescribes neighbours of vertices 0, 4, 8, ... on the cycle.
  private static final int[][] SEEDS = {
    {10, 17, 27, 40, 37, 29, 13, 38, 48},
    {10, 40, 23, 39, 54, 49, 52, 6, 15},
    {15, 21, 47, 54, 43, 56, 49, 36, 1},
    {15, 39, 33, 36, 29, 43, 57, 37, 40},
    {15, 47, 23, 54, 36, 55, 42, 2, 56},
    {9, 17, 50, 27, 33, 38, 3, 6, 40},
    {9, 25, 21, 46, 27, 44, 55, 36, 18},
    {9, 27, 49, 52, 36, 53, 57, 39, 13},
    {9, 29, 39, 49, 46, 36, 33, 10, 40},
    {9, 29, 47, 37, 52, 35, 46, 49, 40},
    {9, 31, 17, 45, 34, 41, 48, 36, 49},
    {9, 31, 41, 21, 55, 45, 5, 38, 43},
    {9, 39, 23, 45, 57, 49, 14, 10, 2},
    {9, 43, 34, 49, 46, 30, 52, 3, 14},
    {9, 43, 34, 51, 48, 52, 57, 7, 13},
    {9, 48, 27, 41, 2, 30, 47, 36, 51},
    {9, 50, 19, 54, 33, 36, 51, 18, 10},
    {9, 53, 44, 34, 55, 40, 50, 17, 57}
  };

  private static void search(final Graph g, final long free, final Set<Graph> graphs) {
    if (free == 0) {
      if (g.girth() >= 9) {
        graphs.add(GraphUtils.canon(g));
      }
      return;
    }
    // Complete the perfect matching, choosing the most constrained vertex.
    int v = -1;
    long best = free;
    for (long s = free; s != 0; s &= s - 1) {
      final int u = Long.numberOfTrailingZeros(s);
      final int[] dist = g.distanceVector(u);
      long choices = 0;
      for (long t = free; t != 0; t &= t - 1) {
        if (dist[Long.numberOfTrailingZeros(t)] >= 8) {
          choices |= Long.lowestOneBit(t);
        }
      }
      if (choices == 0) {
        return;
      }
      if (Long.bitCount(choices) < Long.bitCount(best)) {
        best = choices;
        v = u;
      }
    }
    for (long s = best; s != 0; s &= s - 1) {
      final int u = Long.numberOfTrailingZeros(s);
      g.addEdge(v, u);
      search(g, free ^ (1L << v) ^ (1L << u), graphs);
      g.removeEdge(v, u);
    }
  }

  private static Z count(final long n) {
    if (n == 0) {
      return Z.ONE;
    }
    if (n < ORDER / 2) {
      return Z.ZERO;
    }
    if (n > ORDER / 2) {
      throw new UnsupportedOperationException("No further terms known");
    }
    final Set<Graph> graphs = new HashSet<>();
    for (final int[] seed : SEEDS) {
      final Graph g = GraphFactory.cycle(ORDER);
      long free = (1L << ORDER) - 1;
      int v = 0;
      for (final int u : seed) {
        if (g.degree(u) != 2 || g.degree(v) != 2 || u == v || g.isAdjacent(v, u)) {
          throw new IllegalStateException();
        }
        g.addEdge(v, u);
        free ^= (1L << v) | (1L << u);
        v += 4;
      }
      search(g, free, graphs);
    }
    return Z.valueOf(graphs.size());
  }

  /** Construct the sequence. */
  public A210709() {
    super(0, A210709::count);
  }
}
