package irvine.oeis.a083;

import irvine.math.graph.SemidefiniteAdjacency;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a080.A080858;

/**
 * A083029 Triangle read by rows: T(n,k), n &gt;=1, 0 &lt;= k &lt;= C(n,k), = number of n X n symmetric positive semi-definite matrices with 2's on the main diagonal and 1's and 0's elsewhere and with k 1's above the diagonal.
 * @author Sean A. Irvine
 */
public class A083029 extends A080858 {

  private Z[] mRow = new Z[0];
  private int mK = 0;

  @Override
  protected boolean is(final DefaultMatrix<Q> m) {
    return SemidefiniteAdjacency.is(m);
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      ++mN;
      mRow = SemidefiniteAdjacency.counts(mN, Q.ONE, mN * (mN - 1) / 2, this::is);
      mK = 0;
    }
    return mRow[mK++];
  }
}
