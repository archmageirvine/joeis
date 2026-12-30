package irvine.oeis.a078;

import java.util.HashSet;
import java.util.Set;

import irvine.math.graph.Graph;
import irvine.math.graph.Graph6;
import irvine.math.graph.GraphUtils;
import irvine.math.nauty.GenerateGraphs;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A078639 Number of nonisomorphic graphic matroids of connected graphs on n vertices (equivalently, of rank n-1).
 * @author Gregory Morse
 */
public class A078639 extends EulerTransform {

  private static long component(final Graph graph, final int v, final long excluded) {
    long seen = 1L << v;
    for (int w = graph.nextVertex(v, -1); w >= 0; w = graph.nextVertex(v, w)) {
      if (((seen | excluded) & (1L << w)) == 0) {
        seen |= component(graph, w, excluded | seen);
      }
    }
    return seen;
  }

  // By Whitney's theorem, two blocks have isomorphic cycle matroids
  // precisely when they are related by isomorphisms and twists at
  // separating pairs. Twisting a union amounts to twisting each part.
  private static boolean visit(final Graph graph, final Set<String> seen) {
    if (!seen.add(Graph6.toGraph6(GraphUtils.canon(graph)))) {
      return false;
    }
    final int n = graph.order();
    for (int u = 0; u < n; ++u) {
      for (int v = 0; v < u; ++v) {
        long left = ((1L << n) - 1) ^ (1L << u) ^ (1L << v);
        while (left != 0) {
          final long part = component(graph, Long.numberOfTrailingZeros(left), ~left);
          left ^= part;
          if (left != 0) {
            // Twisting the last part is redundant up to swapping u and v.
            final Graph twist = graph.copy();
            for (long m = part; m != 0; m &= m - 1) {
              final int w = Long.numberOfTrailingZeros(m);
              final boolean a = graph.isAdjacent(u, w);
              if (a != graph.isAdjacent(v, w)) {
                twist.removeEdge(a ? u : v, w);
                twist.addEdge(a ? v : u, w);
              }
            }
            visit(twist, seen);
          }
        }
      }
    }
    return true;
  }

  private static Z blocks(final int n) {
    if (n == 2) {
      return Z.ONE;
    }
    final GenerateGraphs gen = new GenerateGraphs(1);
    gen.setVertices(n);
    gen.setMaxEdges(n * (n - 1) / 2);
    gen.setMaxDeg(n - 1);
    gen.setConnectionLevel(2);
    final Set<String> seen = new HashSet<>();
    final long[] count = {0};
    gen.setProcessor(g -> {
      if (visit(g, seen)) {
        ++count[0];
      }
    });
    gen.sanitizeParams();
    gen.run(0, 0, 0);
    return Z.valueOf(count[0]);
  }

  /** Construct the sequence. */
  public A078639() {
    // Direct sums correspond to multisets of blocks, graded by rank.
    super(1, new LambdaSequence(1, k -> blocks(Math.toIntExact(k + 1))), Z.ONE);
  }
}
