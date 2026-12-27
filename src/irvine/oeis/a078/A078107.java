package irvine.oeis.a078;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A078107 Numbers k such that it is not possible to arrange the numbers from 1 to k in a chain with adjacent links summing to a square.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A078107 extends FiniteSequence {

  /** Construct the sequence. */
  public A078107() {
    super(1, FINITE, new Z[0]);
    // Gerbicz proved that all orders >= 25 admit a chain (see A090461).
    for (int n = 1; n < 25; ++n) {
      // A universal vertex turns a nontrivial chain into a cycle.
      final Graph g = GraphFactory.create(n + 1);
      for (int i = 1; i <= n; ++i) {
        g.addEdge(0, i);
        for (int j = 1; j < i; ++j) {
          if (Predicates.SQUARE.is(i + j)) {
            g.addEdge(i, j);
          }
        }
      }
      if (n == 1 || !g.isHamiltonian()) {
        add(Z.valueOf(n));
      }
    }
  }
}
