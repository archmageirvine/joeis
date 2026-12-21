package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A087859 a(n) is the number of twin primes x-1,x+1 such that x=j*(p(n)#)/p(k), where 1 &lt;= j &lt; p(n+1) and 1 &lt;= k &lt;= n and p(k) doesn't divide j.
 * @author Sean A. Irvine
 */
public class A087859 extends A000040 {

  private Z mPrimorial = Z.ONE;

  @Override
  public Z next() {
    final long p = super.next().longValueExact();
    final long q = mPrime.nextPrime(p);
    mPrimorial = mPrimorial.multiply(p);
    long cnt = 0;
    for (long r = 2; r <= p; r = mPrime.nextPrime(r)) {
      final Z pq = mPrimorial.divide(r);
      for (long j = 1; j < q; ++j) {
        if (j % r != 0) {
          final Z x = pq.multiply(j);
          if (x.subtract(1).isProbablePrime() && x.add(1).isProbablePrime()) {
            ++cnt;
          }
        }
      }
    }
    return Z.valueOf(cnt);
  }
}
