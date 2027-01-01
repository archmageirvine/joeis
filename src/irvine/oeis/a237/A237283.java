package irvine.oeis.a237;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A237283 Primes p with prime(prime(p)) + 2 also prime.
 * @author Gregory Morse
 */
public class A237283 extends Sequence1 {

  private SegmentedPrimeIterator mPrimes;
  private SegmentedPrimeIterator mIndices;
  private SegmentedPrimeIterator mValues;
  private long mIndex = 0;
  private long mValueIndex = 0;

  @Override
  public Z next() {
    if (mPrimes == null) {
      mPrimes = new SegmentedPrimeIterator();
      mIndices = new SegmentedPrimeIterator();
      mValues = new SegmentedPrimeIterator();
    }
    while (true) {
      final long p = mPrimes.nextPrime();
      long q = 0;
      while (mIndex < p) {
        q = mIndices.nextPrime();
        ++mIndex;
      }
      long r = 0;
      while (mValueIndex < q) {
        r = mValues.nextPrime();
        ++mValueIndex;
      }
      if (Predicates.PRIME.is(r + 2)) {
        return Z.valueOf(p);
      }
    }
  }
}
