package irvine.oeis.a377;

import irvine.math.graph.CountEdgeCuts;
import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.oeis.LambdaSequence;

/**
 * A377768 Number of edge cuts in the n-Pell graph.
 * @author Georg Fischer
 */
public class A377768 extends LambdaSequence {

  private static void build(final Graph g, final int[] size, final int n, final int start) {
    if (n > 0) {
      // Prefix 0 or 1 to a shorter word. Join corresponding suffixes.
      final int m = size[n - 1];
      build(g, size, n - 1, start);
      build(g, size, n - 1, start + m);
      for (int k = 0; k < m; ++k) {
        g.addEdge(start + k, start + m + k);
      }
      if (n > 1) {
        // Prefix 22 and connect each such word to its 11 counterpart.
        build(g, size, n - 2, start + 2 * m);
        for (int k = 0; k < size[n - 2]; ++k) {
          g.addEdge(start + 2 * m + k, start + m + size[n - 2] + k);
        }
      }
    }
  }

  static Graph pell(final int n) {
    final int[] size = new int[n + 1];
    size[0] = 1;
    for (int k = 1; k <= n; ++k) {
      size[k] = Math.toIntExact(2L * size[k - 1] + (k > 1 ? size[k - 2] : 0));
    }
    final Graph g = GraphFactory.create(size[n]);
    build(g, size, n, 0);
    return g;
  }

  /** Construct the sequence. */
  public A377768() {
    super(1, n -> CountEdgeCuts.count(pell(n.intValue())));
  }
}
