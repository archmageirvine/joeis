package irvine.oeis.a347;

import irvine.math.graph.CountDominatingSets;
import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347511 Number of minimal dominating sets in the n-Apollonian network.
 * @author Georg Fischer
 */
public class A347511 extends LambdaSequence {

  private static int subdivide(final Graph g, final int a, final int b, final int c, final int v, final int depth) {
    if (depth == 0) {
      return v;
    }
    g.addEdge(a, v);
    g.addEdge(b, v);
    g.addEdge(c, v);
    final int next = subdivide(g, a, b, v, v + 1, depth - 1);
    final int last = subdivide(g, b, c, v, next, depth - 1);
    return subdivide(g, c, a, v, last, depth - 1);
  }

  /**
   * Construct the sequence.
   * @param minimal count minimal dominating sets rather than all irredundant sets
   */
  protected A347511(final boolean minimal) {
    super(1, n -> {
      final int order = Z.THREE.pow(n).add(5).divide2().intValueExact();
      final Graph graph = GraphFactory.complete(3).copy(order);
      subdivide(graph, 0, 1, 2, 3, n.intValue());
      final CountDominatingSets counter = new CountDominatingSets(graph);
      return Z.valueOf(minimal ? counter.minimalDominating() : counter.irredundant(false));
    });
  }

  /** Construct the sequence. */
  public A347511() {
    this(true);
  }
}
