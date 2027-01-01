package irvine.oeis.a400;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.graph.GraphUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400579 Number of spanning trees of the triangular lattice on an n X n torus (n^2 vertices).
 * @author Sean A. Irvine
 */
public class A400579 extends Sequence1 {

  private int mN = 0;

  private int vx(final int i, final int j) {
    return i * mN + j;
  }

  @Override
  public Z next() {
    if (++mN == 2) {
      return Z.valueOf(128); // special case for multiple edges
    }
    final Graph g = GraphFactory.create(mN * mN);
    for (int i = 0; i < mN; ++i) {
      for (int j = 0; j < mN; ++j) {
        final int u = vx(i, j);
        g.addEdge(u, vx((i + 1) % mN, j));
        g.addEdge(u, vx((i + mN - 1) % mN, j));
        g.addEdge(u, vx(i, (j + 1) % mN));
        g.addEdge(u, vx(i, (j + mN - 1) % mN));
        g.addEdge(u, vx((i + 1) % mN, (j + 1) % mN));
        g.addEdge(u, vx((i + mN - 1) % mN, (j + mN - 1) % mN));
      }
    }
    return GraphUtils.numberOfSpanningTrees(g);
  }
}
