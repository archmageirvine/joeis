package irvine.oeis.a338;

import java.util.TreeSet;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphUtils;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.games.PlatonicGraphs;

/**
 * A338603 Resistance distances occurring between vertices of the 5 Platonic solids, expressed over a common denominator of 60.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A338603 extends FiniteSequence {

  /** Construct the sequence. */
  public A338603() {
    super(1, FINITE, new int[0]);
    final TreeSet<Z> values = new TreeSet<>();
    for (final Graph graph : PlatonicGraphs.graphs()) {
      final Z trees = GraphUtils.numberOfSpanningTrees(graph);
      // By vertex transitivity it suffices to measure from vertex 0.
      for (int k = 1; k < graph.order(); ++k) {
        // Add a path 0-v-k. Trees using one new edge contribute 2 * trees;
        // those using both count spanning two-forests separating 0 from k.
        final int v = graph.order();
        final Graph augmented = graph.copy(v + 1);
        augmented.addEdge(0, v);
        augmented.addEdge(v, k);
        values.add(GraphUtils.numberOfSpanningTrees(augmented).subtract(trees.multiply2()).multiply(60).divide(trees));
      }
    }
    for (final Z n : values) {
      add(n);
    }
  }
}
