package irvine.oeis.a081;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A081734 First and smallest sequence of 6 consecutive primes in arithmetic progression.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A081734 extends FiniteSequence {

  /** Construct the sequence. */
  public A081734() {
    super(1, FINITE, new Z[0]);
    final SegmentedPrimeIterator primes = new SegmentedPrimeIterator();
    long p = primes.nextPrime();
    long gap = 0;
    int length = 1;
    while (length < 6) {
      final long q = primes.nextPrime();
      length = q - p == gap ? length + 1 : 2;
      gap = q - p;
      p = q;
    }
    for (int k = length - 1; k >= 0; --k) {
      add(Z.valueOf(p - k * gap));
    }
  }
}
