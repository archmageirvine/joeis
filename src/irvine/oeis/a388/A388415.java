package irvine.oeis.a388;

import irvine.math.graph.GracefulLabelings;
import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A388415 Number of fundamentally different graceful labelings of the 2n-crossed prism graph.
 * @author Georg Fischer
 */
public class A388415 extends Sequence2 {

  private int mN = 2;

  @Override
  public Z next() {
    mN += 2;
    final Graph g = GraphFactory.create(2 * mN);
    for (int k = 0; k < mN; ++k) {
      g.addEdge(k, (k + 1) % mN);
      g.addEdge(mN + k, mN + (k + 1) % mN);
      g.addEdge(k, mN + (k ^ 1));
    }
    return GracefulLabelings.fundamental(g);
  }
}
