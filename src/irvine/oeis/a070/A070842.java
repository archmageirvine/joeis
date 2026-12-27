package irvine.oeis.a070;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A070842 Smallest n-digit number with exactly n prime divisors. There are no further terms.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A070842 extends FiniteSequence {

  private final Fast mPrime = new Fast();

  private long extremum(final boolean largest, final long lo, final long hi, final long product, final long p, final int left) {
    if (left == 0) {
      return product >= lo ? product : 0;
    }
    long best = 0;
    for (long q = mPrime.nextPrime(p); ; q = mPrime.nextPrime(q)) {
      long bound = product;
      for (int j = 0; j < left; ++j) {
        if (bound > hi / q) {
          return best;
        }
        bound *= q;
      }
      for (long t = product; t <= hi / q; ) {
        t *= q;
        final long v = extremum(largest, lo, hi, t, q, left - 1);
        if (v != 0 && (best == 0 || (largest ? v > best : v < best))) {
          best = v;
        }
      }
    }
  }

  /**
   * Construct the sequence.
   * @param largest whether to return the largest number
   */
  protected A070842(final boolean largest) {
    super(1, FINITE, new Z[0]);
    long lo = 1;
    for (int n = 1; ; ++n, lo *= 10) {
      final long v = extremum(largest, lo, 10 * lo - 1, 1, 1, n);
      if (v == 0) {
        // Once the primorial has too many digits, it remains too large.
        return;
      }
      add(Z.valueOf(v));
    }
  }

  /** Construct the sequence. */
  public A070842() {
    this(false);
  }
}
