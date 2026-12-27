package irvine.oeis.a057;

import irvine.math.graph.DigraphConnectivity;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A057276 Triangle T(n,k) of number of strongly connected digraphs on n unlabeled nodes and with k arcs, k=0..n*(n-1).
 * @author Sean A. Irvine
 */
public class A057276 extends Sequence1 {

  private final DigraphConnectivity mGraphs = new DigraphConnectivity(DigraphConnectivity.Kind.STRONG);
  private int mN = 0;
  private int mM = 0;
  private Polynomial<Z> mRow = null;

  @Override
  public Z next() {
    if (++mM > mN * (mN - 1)) {
      ++mN;
      mM = 0;
    }
    if (mM < mN - 1) {
      mGraphs.prepare(mN);
      return Z.ZERO;
    }
    if (mM == mN - 1) {
      mRow = mGraphs.row(mN, mN * (mN - 1));
    }
    return mRow.coeff(mM);
  }
}
