package irvine.oeis.a387;

import irvine.math.graph.GracefulLabelings;
import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;
import irvine.oeis.Sequence3;

/**
 * A387837 Number of fundamentally different graceful labelings of the n-web graph.
 * @author Georg Fischer
 */
public class A387837 extends Sequence3 {

  private int mN = 2;

  @Override
  public Z next() {
    ++mN;
    final Graph g = GraphFactory.create(3 * mN);
    for (int k = 0; k < mN; ++k) {
      g.addEdge(k, (k + 1) % mN);
      g.addEdge(mN + k, mN + (k + 1) % mN);
      g.addEdge(k, mN + k);
      g.addEdge(mN + k, 2 * mN + k);
    }
    return GracefulLabelings.fundamental(g);
  }
}
