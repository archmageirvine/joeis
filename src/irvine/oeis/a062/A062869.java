package irvine.oeis.a062;

import irvine.math.polynomial.Polynomial;
import irvine.math.polynomial.WeightedDyckPaths;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A062869 Triangle read by rows: For n &gt;= 0, k &gt;= 0, T(n,k) is the number of permutations pi of n such that the total distance Sum_i abs(i-pi(i)) = 2k. Equivalently, k = Sum_i max(i-pi(i),0).
 * @author Sean A. Irvine
 */
public class A062869 extends Sequence0 {

  private final WeightedDyckPaths mPaths = new WeightedDyckPaths(h -> (h + 1) / 2, h -> h / 2);
  private Polynomial<Z> mRow = null;
  private int mM = 0;

  @Override
  public Z next() {
    if (mRow == null || ++mM > mRow.degree()) {
      mRow = mPaths.next();
      mM = 0;
    }
    return mRow.coeff(mM);
  }
}
