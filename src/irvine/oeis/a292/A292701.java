package irvine.oeis.a292;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.graph.IndependentSetSweep;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A292701 Number of independent vertex sets and vertex covers in the n-cube-connected cycle graph.
 * @author Georg Fischer
 */
public class A292701 extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param edges count matchings rather than independent vertex sets
   */
  protected A292701(final boolean edges) {
    super(3, n -> {
      final int k = n.intValue();
      final int order = Z.ONE.shiftLeft(k).multiply(k).intValueExact();
      final Graph g = GraphFactory.create(order);
      // Replace each cube vertex by a cycle with one port per coordinate.
      for (int v = 0; v < order; v += k) {
        for (int j = 0; j < k; ++j) {
          g.addEdge(v + j, v + (j + 1) % k);
          final int w = ((v / k) ^ (1 << j)) * k;
          if (w > v) {
            g.addEdge(v + j, w + j);
          }
        }
      }
      return IndependentSetSweep.count(g, edges);
    });
  }

  /** Construct the sequence. */
  public A292701() {
    this(false);
  }
}
