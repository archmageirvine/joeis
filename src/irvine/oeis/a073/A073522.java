package irvine.oeis.a073;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A073522 A set of 25 consecutive primes that form a 5 X 5 magic square with the (non-minimal) magic constant 1703.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A073522 extends FiniteSequence {

  /** Construct the sequence. */
  public A073522() {
    super(1, FINITE, new Z[0]);
    // The specified (nonminimal) magic sum uniquely determines the
    // consecutive primes since their total increases strictly.
    final SegmentedPrimeIterator primes = new SegmentedPrimeIterator();
    final long[] run = new long[25];
    long sum = 0;
    int start = 0;
    while (sum < 5 * 1703) {
      sum -= run[start];
      run[start] = primes.nextPrime();
      sum += run[start];
      start = (start + 1) % run.length;
    }
    if (sum != 5 * 1703) {
      throw new IllegalStateException();
    }
    for (int k = 0; k < run.length; ++k) {
      add(Z.valueOf(run[(start + k) % run.length]));
    }
  }
}
