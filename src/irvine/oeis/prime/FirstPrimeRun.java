package irvine.oeis.prime;

import java.util.function.LongPredicate;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * First run of a given length of consecutive primes satisfying a predicate.
 * @author Gregory Morse
 */
public class FirstPrimeRun extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param offset first index
   * @param length run length
   * @param test condition on each prime
   */
  protected FirstPrimeRun(final int offset, final int length, final LongPredicate test) {
    super(offset, FINITE, new Z[0]);
    final SegmentedPrimeIterator primes = new SegmentedPrimeIterator();
    final long[] run = new long[length];
    int k = 0;
    while (k < length) {
      final long p = primes.nextPrime();
      if (test.test(p)) {
        run[k++] = p;
      } else {
        k = 0;
      }
    }
    for (final long p : run) {
      add(Z.valueOf(p));
    }
  }
}
