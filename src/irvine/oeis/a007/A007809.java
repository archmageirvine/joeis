package irvine.oeis.a007;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A007809 Smallest prime with n distinct digits.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A007809 extends FiniteSequence {

  private static long prime(final Fast primes, final boolean largest, final boolean emirp, final int left, final int used, final long n) {
    if (left == 0) {
      return primes.isPrime(n) && (!emirp || primes.isPrime(Functions.REVERSE.l(n))) ? n : 0;
    }
    for (int k = 0; k < 10; ++k) {
      final int digit = largest ? 9 - k : k;
      if ((digit != 0 || n != 0) && (used & (1 << digit)) == 0) {
        final long p = prime(primes, largest, emirp, left - 1, used | (1 << digit), 10 * n + digit);
        if (p != 0) {
          return p;
        }
      }
    }
    return 0;
  }

  protected A007809(final boolean largest, final boolean emirp) {
    super(1, FINITE, new Z[0]);
    final Fast primes = new Fast();
    // Using all ten digits gives a multiple of 3.
    for (int n = 1; n <= 9; ++n) {
      add(Z.valueOf(prime(primes, largest, emirp, n, 0, 0)));
    }
  }

  protected A007809(final boolean largest) {
    this(largest, false);
  }

  /** Construct the sequence. */
  public A007809() {
    this(false);
  }
}
