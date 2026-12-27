package irvine.oeis.a057;

import irvine.math.graph.DigraphConnectivity;
import irvine.math.polynomial.Polynomial;
import irvine.math.polynomial.PolynomialUtils;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A057278 Triangle T(n,k) of number of digraphs with a source and a sink on n unlabeled nodes and k arcs, k=0..n*(n-1).
 * @author Sean A. Irvine
 */
public class A057278 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A057278(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A057278() {
    super(1);
  }

  private final DigraphConnectivity mGraphs = new DigraphConnectivity(DigraphConnectivity.Kind.BOTH);
  private int mN = 0;
  private int mM = 0;
  private Polynomial<Q> mRow = null;

  protected Polynomial<Q> gfRow(final int n, final int m) {
    return PolynomialUtils.zToQ(mGraphs.row(n, m));
  }

  @Override
  public Z next() {
    if (++mM > mN * (mN - 1)) {
      mM = 0;
      ++mN;
    }
    if (mM < mN - 1) {
      mGraphs.prepare(mN);
      return Z.ZERO;
    }
    if (mM == mN - 1) {
      mRow = gfRow(mN, mN * (mN - 1));
    }
    return mRow.coeff(mM).toZ();
  }
}
