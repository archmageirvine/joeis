package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A402903
 * @author Sean A. Irvine
 */
public class A087714 extends A000040 {

  private Z mPrimorial = Z.ONE;

  @Override
  public Z next() {
    while (true) {
      final Z p = super.next();
      mPrimorial = mPrimorial.multiply(p);
      final Z q = mPrime.nextPrime(p);
      if (mPrimorial.subtract(q).isProbablePrime() && mPrimorial.add(q).isProbablePrime()) {
        return p;
      }
    }
  }
}
