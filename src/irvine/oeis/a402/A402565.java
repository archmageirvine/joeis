package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402565 a(n) = Product_{k=2..n} (prime(k)^2 - 1).
 * @author Sean A. Irvine
 */
public class A402565 extends Sequence1 {

  private Z mProd = Z.ONE;
  private Z mP = Z.ONE;

  @Override
  public Z next() {
    mP = Functions.NEXT_PRIME.z(mP);
    if (!Z.TWO.equals(mP)) {
      mProd = mProd.multiply(mP.square().subtract(1));
    }
    return mProd;
  }
}

