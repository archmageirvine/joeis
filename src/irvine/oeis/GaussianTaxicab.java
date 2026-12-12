package irvine.oeis;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;

/**
 * Enumerate or count Gaussian primes on a first-quadrant taxicab shell.
 * @author Gregory Morse
 */
public final class GaussianTaxicab {

  private final Fast mPrime = new Fast();

  /**
   * Test coordinates in the closed first quadrant for Gaussian primality.
   * @param a real part
   * @param b imaginary part
   * @return whether a+bi is prime
   */
  public boolean isPrime(final long a, final long b) {
    if (a == 0 || b == 0) {
      final long p = a + b;
      return (p & 3) == 3 && mPrime.isPrime(p);
    }
    return mPrime.isPrime(Math.addExact(Math.multiplyExact(a, a), Math.multiplyExact(b, b)));
  }

  /**
   * Count primes in one quarter-plane including just one axis.
   * @param n taxicab radius
   * @return number of primes
   */
  public Z count(final long n) {
    if ((n & 1) == 0) {
      return n == 2 ? Z.ONE : Z.ZERO;
    }
    long count = isPrime(n, 0) ? 1 : 0;
    for (long a = 1; a < n - a; ++a) {
      if (isPrime(a, n - a)) {
        count += 2;
      }
    }
    return Z.valueOf(count);
  }
}
