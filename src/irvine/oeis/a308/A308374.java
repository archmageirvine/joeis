package irvine.oeis.a308;

import irvine.math.graph.CountDominatingSets;
import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A308374 Number of maximal irredundant sets in the n X n X n grid graph.
 * @author Georg Fischer
 */
public class A308374 extends LambdaSequence {

  /** Construct the sequence. */
  public A308374() {
    super(1, n -> Z.valueOf(new CountDominatingSets(GraphFactory.pathPowerGraph(n.intValue(), 3)).irredundant(true)));
  }
}
