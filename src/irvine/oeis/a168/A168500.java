package irvine.oeis.a168;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A168500 Primes n of the form 10000p+100q+r with primes p, q and r, 98&gt;p&gt;q&gt;r&gt;10.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A168500 extends FiniteSequence {

  private final Fast mPrime = new Fast();

  private void search(final int remaining, final long prefix, final long limit) {
    if (remaining == 0) {
      if (mPrime.isPrime(prefix)) {
        add(Z.valueOf(prefix));
      }
    } else {
      for (long p = 11; p < limit; p = mPrime.nextPrime(p)) {
        search(remaining - 1, 100 * prefix + p, p);
      }
    }
  }

  /**
   * Construct the sequence.
   * @param length number of two-digit primes
   */
  protected A168500(final int length) {
    super(1, FINITE, new Z[0]);
    search(length, 0, 100);
  }

  /** Construct the sequence. */
  public A168500() {
    this(3);
  }
}
