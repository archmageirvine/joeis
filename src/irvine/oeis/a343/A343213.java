package irvine.oeis.a343;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphUtils;
import irvine.oeis.FiniteSequence;
import irvine.oeis.games.PlatonicGraphs;

/**
 * A343213 Number of spanning trees of the graphs of the platonic solids sorted by the number of faces.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A343213 extends FiniteSequence {

  /** Construct the sequence. */
  public A343213() {
    super(1, FINITE, new int[0]);
    for (final Graph graph : PlatonicGraphs.graphs()) {
      add(GraphUtils.numberOfSpanningTrees(graph));
    }
  }
}
