package irvine.oeis.a381;

import irvine.math.graph.CountDominatingSets;
import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A381797 Number of connected dominating sets in the n X n X n grid graph.
 * @author Georg Fischer
 */
public class A381797 extends LambdaSequence {

  /** Construct the sequence. */
  public A381797() {
    super(1, n -> Z.valueOf(new CountDominatingSets(GraphFactory.pathPowerGraph(n.intValue(), 3)).dominating(true)));
  }
}
