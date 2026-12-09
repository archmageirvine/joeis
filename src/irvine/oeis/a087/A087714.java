package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A087714 Primes p = prime(i) such that p(i)# - p(i+1) and p(i)# + p(i+1) are both primes, where p# = A002110.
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
