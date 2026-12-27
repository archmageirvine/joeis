package irvine.oeis.a060;

import irvine.math.polynomial.Polynomial;
import irvine.math.set.Tricoverings;
import irvine.math.z.Z;
import irvine.oeis.a188.A188445;

/**
 * A060487 Triangle T(n,k) of k-block tricoverings of an n-set (n &gt;= 3, k &gt;= 4).
 * @author Sean A. Irvine
 */
public class A060487 extends A188445 {
  private final Tricoverings mCounts = new Tricoverings(true);
  private int mN = 2;
  private int mK = 4;
  private Polynomial<Z> mRow;

  /** Construct the sequence. */
  public A060487() {
    setOffset(3);
  }

  @Override
  public Z next() {
    if (++mK > 2 * mN) {
      mRow = mCounts.row(++mN);
      mK = 4;
    }
    return mRow.coeff(mK);
  }
}
