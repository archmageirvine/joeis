package irvine.oeis.a370;

import java.util.Arrays;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A370312 Number of chordless cycles in the n-middle layer graph.
 * @author Georg Fischer
 */
public class A370312 extends LambdaSequence {

  // Both families are arc-transitive. Count induced cycles through one
  // directed edge, then account for the two orientations and all roots.
  private static void search(final int[][] adj, final int v, final int length, final int[] blocked, final Z[] counts) {
    if (length > 2 && adj[v][0] == 0) {
      counts[length] = counts[length].add(1);
      return;
    }
    for (final int w : adj[v]) {
      ++blocked[w];
    }
    for (final int w : adj[v]) {
      if (w != 0 && blocked[w] == 1) {
        search(adj, w, length + 1, blocked, counts);
      }
    }
    for (final int w : adj[v]) {
      --blocked[w];
    }
  }

  private static Z cycles(final Graph g) {
    final Z[] counts = new Z[g.order() + 1];
    Arrays.fill(counts, Z.ZERO);
    final int[] blocked = new int[g.order()];
    final int first = g.nextVertex(0, -1);
    blocked[first] = 1;
    final int[][] adj = new int[g.order()][];
    for (int v = 0; v < g.order(); ++v) {
      adj[v] = new int[Math.toIntExact(g.degree(v))];
      int i = 0;
      for (int w = g.nextVertex(v, -1); w >= 0; w = g.nextVertex(v, w)) {
        adj[v][i++] = w;
      }
    }
    search(adj, first, 2, blocked, counts);
    Z sum = Z.ZERO;
    // GraphData excludes triangles from chordless cycles.
    for (int k = 4; k < counts.length; ++k) {
      sum = sum.add(counts[k].multiply(g.size()).divide(k));
    }
    return sum;
  }

  /**
   * Construct the sequence.
   * @param middle use the bipartite double cover of the odd graph
   */
  protected A370312(final boolean middle) {
    super(1, n -> {
      final int k = middle ? n.intValue() : n.intValue() - 1;
      if (k == 0) {
        return Z.ZERO;
      }
      final Graph odd = GraphFactory.kneser(2 * k + 1, k);
      if (!middle) {
        return cycles(odd);
      }
      final int m = odd.order();
      final Graph g = GraphFactory.create(2 * m);
      for (int v = 0; v < m; ++v) {
        for (int w = odd.nextVertex(v, -1); w >= 0; w = odd.nextVertex(v, w)) {
          g.addEdge(v, w + m);
        }
      }
      return cycles(g);
    });
  }

  /** Construct the sequence. */
  public A370312() {
    this(true);
  }
}
