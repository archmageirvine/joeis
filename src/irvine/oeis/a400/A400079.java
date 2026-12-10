package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400079 a(1) = 1; for n &gt;= 1, a(n+1) = 2*a(n) if the product of prime terms among {a(1), ..., a(n)} is greater than a(n), otherwise a(n+1) = a(n) + 1.
 * @author Sean A. Irvine
 */
public class A400079 extends Sequence1 {

  private Z mA = null;
  private Z mProd = Z.ONE;

  @Override
  public Z next() {
    if (mA == null) {
      mA = Z.ONE;
      return Z.ONE;
    }
    if (mProd.compareTo(mA) > 0) {
      mA = mA.multiply2();
    } else {
      mA = mA.add(1);
      if (mA.isProbablePrime()) {
        mProd = mProd.multiply(mA);
      }
    }
    return mA;
  }
}
