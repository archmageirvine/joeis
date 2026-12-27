package irvine.oeis.a370;

import irvine.math.graph.ConnectedGraphTable;
import irvine.math.z.Z;
import irvine.oeis.a123.A123551;

/**
 * A370063 Triangle read by rows: T(n,k) is the number of unlabeled loopless multigraphs without endpoints with n edges covering k vertices, 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A370063 extends A123551 {
  private int mN = -1;
  private int mK = 0;
  private final ConnectedGraphTable mCounts = new ConnectedGraphTable(false, true, true);

  @Override
  protected boolean hasMultipleEdges() {
    return true;
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
    }
    return mCounts.covering(mK, mN);
  }
}
