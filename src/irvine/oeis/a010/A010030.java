package irvine.oeis.a010;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A010030 Irregular triangle read by rows: T(n,k) (n &gt;= 1, 0 &lt;= k &lt;= [n/2]) =  number of permutations of 1..n with [n/2]-k runs of consecutive pairs up and down (divided by 2).
 * @author Sean A. Irvine
 */
public class A010030 extends Sequence1 {

  private Polynomial<Z> mRow;
  private int mN = 0;
  private int mM = 0;

  @Override
  public Z next() {
    if (--mM < 0) {
      ++mN;
      mM = mN / 2;
      mRow = A010029.row(mN, true);
    }
    return mN == 1 ? Z.ONE : mRow.coeff(mM).divide2();
  }
}
