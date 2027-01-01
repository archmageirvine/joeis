package irvine.oeis.a141;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A141279 Primes p such that p - 6^2, p - 6, p + 6 and p + 6^2 are also primes.
 * @author Gregory Morse
 */
public class A141279 extends Sequence1 {

  private SegmentedPrimeIterator mPrimes;

  @Override
  public Z next() {
    if (mPrimes == null) {
      mPrimes = new SegmentedPrimeIterator();
    }
    while (true) {
      final long p = mPrimes.nextPrime();
      if (Predicates.PRIME.is(p - 36) && Predicates.PRIME.is(p - 6)
        && Predicates.PRIME.is(p + 6) && Predicates.PRIME.is(p + 36)) {
        return Z.valueOf(p);
      }
    }
  }
}
