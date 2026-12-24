package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087900 2*3*5*6*...*a(n) -+ 1 are primes, with a(n+1) &gt; a(n).
 * @author Sean A. Irvine
 */
public class A087900 extends Sequence1 {

  private Z mProd = null;
  private long mN = 2;

  @Override
  public Z next() {
    if (mProd == null) {
      mProd = Z.TWO;
      return Z.TWO;
    }
    while (true) {
      final Z t = mProd.multiply(++mN);
      if (t.subtract(1).isProbablePrime() && t.add(1).isProbablePrime()) {
        mProd = t;
        return Z.valueOf(mN);
      }
    }
  }
}
