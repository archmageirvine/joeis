package irvine.oeis.a060;

import irvine.math.polynomial.Polynomial;
import irvine.math.polynomial.WeightedDyckPaths;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A060627 1 + Sum_{n &gt;= 1} Sum_{k = 0..n-1} (-1)^n*T(n,k)*y^(2*k)*x^(2*n)/(2*n)! = JacobiCN(x,y).
 * @author Sean A. Irvine
 */
public class A060627 extends Sequence1 {

  private final WeightedDyckPaths mPaths = new WeightedDyckPaths(h -> (long) h * h, h -> 1 - (h & 1));
  private Polynomial<Z> mRow = mPaths.next();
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
