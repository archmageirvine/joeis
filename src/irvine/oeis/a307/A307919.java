package irvine.oeis.a307;

import irvine.math.graph.CountSimplePaths;
import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.graph.GraphUtils;
import irvine.oeis.LambdaSequence;

/**
 * A307919 Number of (undirected) paths in the n X n torus grid graph.
 * @author Georg Fischer
 */
public class A307919 extends LambdaSequence {

  /** Construct the sequence. */
  public A307919() {
    super(3, n -> {
      final Graph cycle = GraphFactory.cycle(n.intValue());
      final Graph torus = GraphUtils.boxProduct(cycle, cycle);
      // All vertices are equivalent and each path has two endpoints.
      return new CountSimplePaths(torus, false, false).countFromZero().multiply(torus.order()).divide2();
    });
  }
}
