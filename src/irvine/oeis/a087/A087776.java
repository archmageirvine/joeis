package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A087776 Primes prime(k) such that -prime(k-2) + 2*prime(k-1) - 2*prime(k+1) + prime(k+2) == 0.
 * @author Sean A. Irvine
 */
public class A087776 extends A000040 {

  @Override
  public Z next() {
    while (true) {
      final Z p = super.next();
      final Z pm1 = mPrime.prevPrime(p);
      final Z pp1 = mPrime.nextPrime(p);
      if (pm1.multiply2().subtract(mPrime.prevPrime(pm1)).subtract(pp1.multiply2()).add(mPrime.nextPrime(pp1)).isZero()) {
        return p;
      }
    }
  }
}

