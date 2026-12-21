package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A087864 Primes generated from A039726.
 * @author Sean A. Irvine
 */
public class A087864 extends A000040 {

  private Z mProd = Z.ONE;

  @Override
  public Z next() {
    while (true) {
      final Z p = super.next();
      final Z a = mProd.multiply(p);
      final Z a1 = a.add(1);
      if (a1.isProbablePrime()) {
        mProd = a;
        return a1;
      }
    }
  }
}
