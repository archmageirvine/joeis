package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A087941 a(n) is the number of consecutive primes x-2,x+2 such that x=j*(p(n)#/2)/p(k), where 1 &lt;= j &lt; p(n+1) and 2 &lt;= k &lt;= n and p(k) doesn't divide j.
 * @author Sean A. Irvine
 */
public class A087941 extends A000040 {

  private Z mHalfPrimorial = Z.ONE;

  @Override
  public Z next() {
    final long p = super.next().longValueExact();
    final long q = mPrime.nextPrime(p);
    if (p != 2) {
      mHalfPrimorial = mHalfPrimorial.multiply(p);
    }
    long cnt = 0;
    for (long r = 2; r <= p; r = mPrime.nextPrime(r)) {
      final Z[] pqs = mHalfPrimorial.divideAndRemainder(r);
      if (pqs[1].isZero()) {
        final Z pq = pqs[0];
        for (long j = 1; j < q; ++j) {
          if (j % r != 0) {
            final Z x = pq.multiply(j);
            final Z lo = x.subtract(2);
            if (lo.isProbablePrime() && mPrime.nextPrime(lo).equals(lo.add(4))) {
              ++cnt;
            }
          }
        }
      }
    }
    return Z.valueOf(cnt);
  }
}
