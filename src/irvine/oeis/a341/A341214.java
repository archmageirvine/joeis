package irvine.oeis.a341;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A341214 a(n) is the smallest prime p such that p, p - 1, p - 2, ..., p - n + 1 have 2, 4, 6, ..., 2*n divisors respectively.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A341214 extends FiniteSequence {

  /** Construct the sequence. */
  public A341214() {
    super(1, FINITE, new int[0]);
    // Schoenfield showed that there are no solutions beyond n = 5.
    final Fast prime = new Fast();
    long p = 2;
    for (int n = 1; n <= 4; ++n) {
      while (!is(p, n)) {
        p = prime.nextPrime(p);
      }
      add(Z.valueOf(p));
    }
    // tau(p-4) = 10 forces p-4 = q^4*r or q^9. In particular q^4 divides p-4.
    // q = 3 is impossible since then 6 divides p-1 and tau(p-1) > 4.
    for (long lo = p; ; lo *= 2) {
      long best = 2 * lo;
      for (long q = 5; q * q * q * q < best; q = prime.nextPrime(q)) {
        final long step = q * q * q * q;
        for (long k = ((lo - 5) / step + 1) * step + 4; k < best; k += step) {
          if (prime.isPrime(k) && is(k, 5)) {
            best = k;
          }
        }
      }
      if (best < 2 * lo) {
        add(Z.valueOf(best));
        break;
      }
    }
  }

  private static boolean is(final long p, final int n) {
    for (int k = 1; k < n; ++k) {
      if (Functions.SIGMA0.l(p - k) != 2 * (k + 1)) {
        return false;
      }
    }
    return true;
  }
}
