package irvine.oeis.a296;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;

/**
 * A296916 List of coefficients of reduced chromatic polynomial of icosahedron, highest order terms first.
 * @author Georg Fischer, Gregory Morse
 */
public class A296916 extends A296912 {

  private static Graph icosahedron() {
    final Graph g = GraphFactory.create(12);
    for (int k = 0; k < 5; ++k) {
      final int j = (k + 1) % 5;
      g.addEdge(k, j);
      g.addEdge(k + 5, j + 5);
      g.addEdge(k, 10);
      g.addEdge(k + 5, 11);
      g.addEdge(k, k + 5);
      g.addEdge(k, j + 5);
    }
    return g;
  }

  /** Construct the sequence. */
  public A296916() {
    super(icosahedron(), 4, false);
  }
}
