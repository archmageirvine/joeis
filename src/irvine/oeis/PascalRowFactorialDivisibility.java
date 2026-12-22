package irvine.oeis;

import irvine.factor.prime.Fast;

/**
 * Factorial divisibility tests for products of rows of Pascal's triangle.
 * @author Gregory Morse
 */
public final class PascalRowFactorialDivisibility {

  private static final Fast PRIME = new Fast();

  private PascalRowFactorialDivisibility() { }

  private static long factorialValuation(long n, final long p) {
    long v = 0;
    while ((n /= p) != 0) {
      v += n;
    }
    return v;
  }

  private static long rowValuation(final long n, final long p) {
    long v = 0;
    for (long d = p; d <= n; d *= p) {
      // Sum floor(n/d)-floor(k/d)-floor((n-k)/d) over 0 <= k <= n.
      v += (n / d) * (d - n % d - 1);
      if (d > n / p) {
        break;
      }
    }
    return v;
  }

  /**
   * Return the greatest m for which m! divides the row product.
   * @param n row of Pascal's triangle
   * @return largest factorial argument
   */
  public static long largestFactorial(final long n) {
    long hi = PRIME.nextPrime(n) - 1;
    for (long p = 2; p <= hi; p = PRIME.nextPrime(p)) {
      final long v = rowValuation(n, p);
      if (factorialValuation(hi, p) > v) {
        long lo = p - 1;
        while (lo < hi) {
          final long m = hi - (hi - lo) / 2;
          if (factorialValuation(m, p) <= v) {
            lo = m;
          } else {
            hi = m - 1;
          }
        }
      }
    }
    return hi;
  }

  /**
   * Test whether n! divides the product of row n.
   * @param n row of Pascal's triangle
   * @return true if divisible
   */
  public static boolean divides(final long n) {
    for (long p = 2; p <= n; p = PRIME.nextPrime(p)) {
      if (rowValuation(n, p) < factorialValuation(n, p)) {
        return false;
      }
    }
    return true;
  }
}
