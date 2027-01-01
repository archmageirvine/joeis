package irvine.oeis.a238;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A238056 Primes which are the concatenation of two primes in exactly one way.
 * @author Gregory Morse
 */
public class A238056 extends Sequence1 {

  private final int mWays;
  private SegmentedPrimeIterator mPrimes;

  protected A238056(final int ways) {
    mWays = ways;
  }

  /** Construct the sequence. */
  public A238056() {
    this(1);
  }

  private int count(final long p) {
    int count = 0;
    for (long d = 10; d <= p; d *= 10) {
      final long suffix = p % d;
      if (suffix >= d / 10 && Predicates.PRIME.is(p / d) && Predicates.PRIME.is(suffix)) {
        ++count;
      }
      if (d > p / 10) {
        break;
      }
    }
    return count;
  }

  @Override
  public Z next() {
    if (mPrimes == null) {
      mPrimes = new SegmentedPrimeIterator();
    }
    while (true) {
      final long p = mPrimes.nextPrime();
      if (count(p) == mWays) {
        return Z.valueOf(p);
      }
    }
  }
}
