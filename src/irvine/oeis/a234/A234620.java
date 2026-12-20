package irvine.oeis.a234;

import irvine.math.graph.CountSimplePaths;
import irvine.math.graph.GraphFactory;
import irvine.oeis.LambdaSequence;

/**
 * A234620 Numbers of undirected cycles in the n X n X n grid graph.
 * @author Georg Fischer
 */
public class A234620 extends LambdaSequence {

  /** Construct the sequence. */
  public A234620() {
    super(1, n -> new CountSimplePaths(GraphFactory.pathPowerGraph(n.intValue(), 3), true, false).count());
  }
}
