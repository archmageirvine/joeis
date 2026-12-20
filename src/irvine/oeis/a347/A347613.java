package irvine.oeis.a347;

import irvine.math.graph.CountDominatingSets;
import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.graph.GraphUtils;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347613 Number of maximal irredundant sets in the torus grid graph C_n square C_n.
 * @author Georg Fischer
 */
public class A347613 extends LambdaSequence {

  /** Construct the sequence. */
  public A347613() {
    super(3, n -> {
      final Graph cycle = GraphFactory.cycle(n.intValue());
      return Z.valueOf(new CountDominatingSets(GraphUtils.boxProduct(cycle, cycle)).irredundant(true));
    });
  }
}
