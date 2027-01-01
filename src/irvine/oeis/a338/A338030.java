package irvine.oeis.a338;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A338030 Primes p such that reverse(p), reverse(2*p) and reverse(2*reverse(p)) are all primes, where reverse = A004086.
 * @author Gregory Morse
 */
public class A338030 extends Sequence1 {

  private SegmentedPrimeIterator mPrimes;

  @Override
  public Z next() {
    if (mPrimes == null) {
      mPrimes = new SegmentedPrimeIterator();
    }
    while (true) {
      final long p = mPrimes.nextPrime();
      final long q = Functions.REVERSE.l(p);
      if (Predicates.PRIME.is(q) && Predicates.PRIME.is(Functions.REVERSE.l(2 * p))
        && Predicates.PRIME.is(Functions.REVERSE.l(2 * q))) {
        return Z.valueOf(p);
      }
    }
  }
}
