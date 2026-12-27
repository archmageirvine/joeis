package irvine.oeis.a010;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.nauty.Multigraph;
import irvine.math.nauty.Nauty;
import irvine.math.nauty.OptionBlk;
import irvine.math.nauty.StatsBlk;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A010360 Triangle of rooted multi-edge stars with n edges by degree of root.
 * @author Gregory Morse
 */
public class A010360 extends Sequence1 {

  private int mEdges = 1;
  private int mDegree = 1;
  private long[] mRow;

  private void rooted(final Graph g) {
    final int n = g.order();
    final int[] orbits = new int[n];
    new Nauty(g, new int[n], new int[n], null, orbits, new OptionBlk(), new StatsBlk(), new long[100]);
    final Multigraph multi = new Multigraph(null);
    multi.setProcessor((v, e, deg) -> ++mRow[deg[0]]);
    // Put one root from each vertex orbit first and fix it when assigning edge multiplicities.
    for (int r = 0; r < n; ++r) {
      if (orbits[r] == r) {
        final Graph h = GraphFactory.create(n);
        for (int i = 0; i < n; ++i) {
          for (int j = 0; j < i; ++j) {
            if (g.isAdjacent(i, j)) {
              h.addEdge(i == r ? 0 : i, j == r ? 0 : j == 0 ? r : j);
            }
          }
        }
        multi.multi(h, 1, mEdges, mEdges, Multigraph.NOLIMIT, mEdges, false);
      }
    }
  }

  @Override
  public Z next() {
    if (++mDegree > mEdges) {
      ++mEdges;
      mDegree = 2;
      mRow = new long[mEdges + 1];
      mRow[mEdges] = 1; // Two vertices joined by parallel edges.
      for (int k = 3; k <= mEdges; ++k) {
        A010356.generate(k, mEdges, false, this::rooted);
      }
    }
    return Z.valueOf(mRow[mDegree]);
  }
}
