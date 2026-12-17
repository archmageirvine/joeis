package irvine.oeis.a099;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A099629 Smallest and largest primes pairwise displayed with k digits from k=1,...,9 with distinct decimal digits.
 * @author Georg Fischer
 */
public class A099629 extends FiniteSequence {

  private final Fast mPrime = new Fast();

  private long search(final long prefix, final int mask, final int remaining, final boolean largest) {
    if (remaining == 0) {
      return mPrime.isPrime(prefix) ? prefix : 0;
    }
    for (int k = 0; k < 10; ++k) {
      final int d = largest ? 9 - k : k;
      if ((d != 0 || prefix != 0) && (mask & (1 << d)) == 0) {
        final long p = search(10 * prefix + d, mask | (1 << d), remaining - 1, largest);
        if (p != 0) {
          return p;
        }
      }
    }
    return 0;
  }

  /** Construct the sequence. */
  public A099629() {
    super(1, FINITE, new Z[0]);
    for (int k = 1; k <= 9; ++k) {
      add(Z.valueOf(search(0, 0, k, false)));
      add(Z.valueOf(search(0, 0, k, true)));
    }
  }
}
