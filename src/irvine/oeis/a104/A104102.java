package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A104102 Number of primes &gt;= p(n)# and &lt; p(n)# + p(n+1)^2 where p(i)=i-th prime, p(i)#=i-th primorial.
 * @author Sean A. Irvine
 */
public class A104102 extends A000040 {

  private Z mPrimorial = Z.ONE;

  @Override
  public Z next() {
    final Z p = super.next();
    mPrimorial = mPrimorial.multiply(p);
    final Z q = mPrime.nextPrime(p);
    final Z end = mPrimorial.add(q.square());
    long cnt = 0;
    for (Z r = mPrime.nextPrime(mPrimorial.subtract(1)); r.compareTo(end) < 0; r = mPrime.nextPrime(r)) {
      ++cnt;
    }
    return Z.valueOf(cnt);
  }
}
