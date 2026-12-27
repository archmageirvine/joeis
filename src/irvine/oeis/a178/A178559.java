package irvine.oeis.a178;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A178559 Smallest prime using the digit n exactly n times.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178559 extends FiniteSequence {

  private static long search(final Fast primes, final boolean emirp, final int digit, final int need, final int left, final long n) {
    if (left == 0) {
      if (primes.isPrime(n)) {
        final long r = Functions.REVERSE.l(n);
        if (!emirp || (r != n && primes.isPrime(r))) {
          return n;
        }
      }
      return 0;
    }
    for (int d = n == 0 ? 1 : 0; d < 10; ++d) {
      final int remaining = need - (d == digit ? 1 : 0);
      if (remaining >= 0 && remaining < left) {
        final long p = search(primes, emirp, digit, remaining, left - 1, 10 * n + d);
        if (p != 0) {
          return p;
        }
      }
    }
    return 0;
  }

  protected A178559(final boolean emirp) {
    super(1, FINITE, new Z[0]);
    final Fast primes = new Fast();
    for (int d = 1; d <= 9; ++d) {
      int len = d;
      long p;
      do {
        p = search(primes, emirp, d, d, len++, 0);
      } while (p == 0);
      add(Z.valueOf(p));
    }
  }

  /** Construct the sequence. */
  public A178559() {
    this(false);
  }
}
