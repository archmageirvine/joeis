package irvine.oeis.a047;

import java.util.function.LongPredicate;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.oeis.prime.FirstPrimeRun;

/**
 * A047989 6 consecutive primes p such that each 2p+1 is also prime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A047989 extends FirstPrimeRun {

  private static LongPredicate sophieGermain() {
    return new LongPredicate() {
      private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
      private long mQ = 2;

      @Override
      public boolean test(final long p) {
        while (mQ < 2 * p + 1) {
          mQ = mPrimes.nextPrime();
        }
        return mQ == 2 * p + 1;
      }
    };
  }

  /** Construct the sequence. */
  public A047989() {
    super(0, 6, sophieGermain());
  }
}
