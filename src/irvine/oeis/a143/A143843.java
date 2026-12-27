package irvine.oeis.a143;

import java.util.HashSet;
import java.util.Set;

import irvine.math.graph.Graph;
import irvine.math.graph.Graph6;
import irvine.math.graph.GraphFactory;
import irvine.math.graph.GraphUtils;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A143843 Number of graphs with n-connectivity which are minor-minimal intrinsically linked in the 3-dimensional real projective space RP^3.
 * @author Georg Fischer
 */
public class A143843 extends LambdaSequence {

  // Replace a triangle by a Y.
  private static Graph exchange(final Graph g, final int a, final int b, final int c) {
    final int n = g.order();
    final Graph h = g.copy(n + 1);
    h.removeEdge(a, b);
    h.removeEdge(b, c);
    h.removeEdge(c, a);
    h.addEdge(a, n);
    h.addEdge(b, n);
    h.addEdge(c, n);
    return h;
  }

  private static Graph[] family() {
    // The Petersen family excluding K_{4,4} minus an edge.
    final Graph k6 = GraphFactory.complete(6);
    final Graph k331 = GraphFactory.complete(7);
    for (int i = 0; i < 6; ++i) {
      k331.removeEdge(i, 3 * (i / 3) + (i + 1) % 3);
    }
    final Graph p7 = exchange(k6, 0, 1, 2);
    final Graph p8 = exchange(p7, 0, 3, 4);
    final Graph p9 = exchange(p8, 1, 3, 5);
    return new Graph[] {k6, k331, p7, p8, p9, GraphFactory.petersen(5, 2)};
  }

  private static long pairs(final long n) {
    return n * (n + 1) / 2;
  }

  private static Z count(final long n) {
    if (n < 0 || n > 2) {
      throw new UnsupportedOperationException("Only connectivities 0 through 2 supported");
    }
    // Foisy et al., arXiv:0809.0454, Theorem 4 and Tables 1-2.
    final Graph[] graphs = family();
    if (n == 0) {
      return Z.valueOf(pairs(graphs.length));
    }
    final Set<String> classes = new HashSet<>();
    final Set<String> ordered = new HashSet<>();
    for (final Graph g : graphs) {
      final int m = g.order();
      // Pendant vertices distinguish the gluing sites (minimum degree at least 3).
      for (int i = 0; i < m; ++i) {
        final Graph h = g.copy(m + 1);
        h.addEdge(i, m);
        if (n == 1) {
          classes.add(Graph6.toGraph6(GraphUtils.canon(h)));
        } else {
          for (int j = 0; j < m; ++j) {
            if (i != j) {
              final Graph p = h.copy(m + 2);
              p.addEdge(j, m + 1);
              if (i < j) {
                classes.add(Graph6.toGraph6(GraphUtils.canon(p)));
              }
              final Graph q = p.copy(m + 3);
              q.addEdge(j, m + 2);
              ordered.add(Graph6.toGraph6(GraphUtils.canon(q)));
            }
          }
        }
      }
    }
    // A second gluing is possible precisely when neither pair admits a flip.
    return Z.valueOf(pairs(classes.size()) + (n == 2 ? pairs(ordered.size() - classes.size()) : 0));
  }

  /** Construct the sequence. */
  public A143843() {
    super(0, A143843::count);
  }
}
