package irvine.oeis.a087;

import java.util.LinkedList;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A087822 Sequence of j such that P=(j*P(i)#)/2 - 2 and P+4 are consecutive primes, where j is odd, 0 &lt; j &lt; P(i+1) and P(i) denotes i-th prime.
 * @author Sean A. Irvine
 */
public class A087822 extends A000040 {

  private final LinkedList<Long> mA = new LinkedList<>();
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
          mA.add(j);
        }
      }
    }
    return Z.valueOf(mA.pollFirst());
  }
}
