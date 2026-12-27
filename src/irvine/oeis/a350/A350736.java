package irvine.oeis.a350;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A350736 Lesser twin primes p such that 4*p is the sum of two consecutive primes.
 * @author Gregory Morse
 */
public class A350736 extends Sequence1 {

  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
  private long mP = mPrimes.nextPrime();

  @Override
  public Z next() {
    while (true) {
      final long p = mP;
      mP = mPrimes.nextPrime();
      final long sum = Math.addExact(p, mP);
      if (sum % 4 == 0) {
        final Z t = Z.valueOf(sum / 4);
        if (t.isProbablePrime() && t.add(2).isProbablePrime()) {
          return t;
        }
      }
    }
  }
}
