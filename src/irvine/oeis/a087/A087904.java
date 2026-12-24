package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A087904 a(n) = the number of twin primes j*(p(n)#)+-1, for 1&lt;=j&lt;(p(n+1))^2.
 * @author Sean A. Irvine
 */
public class A087904 extends A000040 {

  private Z mPrimorial = Z.ONE;

  @Override
  public Z next() {
    final Z p = super.next();
    mPrimorial = mPrimorial.multiply(p);
    Z t = mPrimorial;
    final long q = mPrime.nextPrime(p).longValueExact();
    long cnt = 0;
    for (long j = 1; j < q * q; ++j) {
      if (t.subtract(1).isProbablePrime() && t.add(1).isProbablePrime()) {
        ++cnt;
      }
      t = t.add(mPrimorial);
    }
    return Z.valueOf(cnt);
  }
}
