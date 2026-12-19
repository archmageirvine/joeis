package irvine.oeis.a087;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A087820 Primes P of the form P=(j*P(i)#)/2 - 2 such that P+4 is the next prime, where j is odd, 0 &lt; j &lt; P(i+1), P(i) = i-th prime, P(i)# = i-th primorial (A002110).
 * @author Sean A. Irvine
 */
public class A087820 extends A000040 {

  private final TreeSet<Z> mA = new TreeSet<>();
  private Z mHalfPrimorial = Z.ONE;

  @Override
  public Z next() {
    while (mA.isEmpty()) {
      final Z p = super.next();
      if (!Z.TWO.equals(p)) {
        mHalfPrimorial = mHalfPrimorial.multiply(mP);
      }
      final long q = mPrime.nextPrime(p).longValueExact();
      for (long j = 1; j < q; j += 2) {
        final Z cand = mHalfPrimorial.multiply(j).subtract(2);
        if (cand.isProbablePrime() && mPrime.nextPrime(cand).subtract(4).equals(cand)) {
          mA.add(cand);
        }
      }
    }
    return mA.pollFirst();
  }
}
