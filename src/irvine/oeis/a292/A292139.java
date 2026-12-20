package irvine.oeis.a292;

import irvine.math.graph.CountSimplePaths;
import irvine.math.graph.GraphFactory;
import irvine.oeis.LambdaSequence;

/**
 * A292139 Number of (undirected) paths in the n X n X n grid graph.
 * @author Georg Fischer
 */
public class A292139 extends LambdaSequence {

  /** Construct the sequence. */
  public A292139() {
    super(1, n -> new CountSimplePaths(GraphFactory.pathPowerGraph(n.intValue(), 3), false, false).count());
  }
}
