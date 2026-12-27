package irvine.oeis.a369;

import irvine.math.graph.ConnectedGraphTable;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A369932 Triangle read by rows: T(n,k) is the number of unlabeled simple graphs with n edges and k vertices and without endpoints or isolated vertices.
 * @author Gregory Morse
 */
public class A369932 extends Sequence1 {
  protected final ConnectedGraphTable mGraphs = new ConnectedGraphTable(false, false, true);
  private int mN = 0;
  private int mK = 0;

  protected Z count(final int n, final int k) {
    return mGraphs.covering(k, n);
  }

  protected Polynomial<Q> graphCounts(final int n) {
    final Polynomial<Q> row = Polynomial.create(n == 0 ? new Q(count(0, 0)) : Q.ZERO);
    for (int k = 1; k <= n; ++k) {
      row.add(new Q(count(n, k)));
    }
    return row;
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 1;
    }
    return count(mN, mK);
  }
}
