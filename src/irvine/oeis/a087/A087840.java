package irvine.oeis.a087;

import java.util.LinkedList;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A087840 Sequence of primes P(i) such that j*P(i)# - P(i+1) and j*P(i)# + P(i+1) are consecutive primes with 0 &lt; j &lt; P(i+1).
 * @author Sean A. Irvine
 */
public class A087840 extends A000040 {

  private final LinkedList<Z> mA = new LinkedList<>();
  private Z mPrimorial = Z.ONE;

  @Override
  public Z next() {
    while (mA.isEmpty()) {
      final Z p = super.next();
      mPrimorial = mPrimorial.multiply(mP);
      final long q = mPrime.nextPrime(p).longValueExact();
      for (long j = 1; j < q; ++j) {
        final Z pj = mPrimorial.multiply(j);
        final Z pjq = pj.subtract(q);
        if (pjq.isProbablePrime() && mPrime.nextPrime(pjq).equals(pj.add(q))) {
          mA.add(p);
        }
      }
    }
    return mA.pollFirst();
  }
}
