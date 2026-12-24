package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087901 Twin primes associated with A087900.
 * @author Sean A. Irvine
 */
public class A087901 extends Sequence1 {

  private Z mA = null;
  private Z mProd = Z.TWO;
  private long mN = 2;

  @Override
  public Z next() {
    if (mA != null) {
      final Z t = mA;
      mA = null;
      return t;
    }
    while (true) {
      final Z t = mProd.multiply(++mN);
      if (t.subtract(1).isProbablePrime() && t.add(1).isProbablePrime()) {
        mA = t.add(1);
        mProd = t;
        return t.subtract(1);
      }
    }
  }
}
