package irvine.oeis.a272;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A272381 Primes p == 1 (mod 3) for which A261029(10*p) = 2.
 * @author Georg Fischer
 */
public class A272381 extends FiniteSequence {

  // With u = y-x and v = z-y the form is (3x+2u+v)(u^2+uv+v^2).
  private static int count(final int n, final boolean tail) {
    int ways = 0;
    for (int u = 0; u * u <= n; ++u) {
      for (int v = u == 0 ? 1 : 0; ; ++v) {
        final int d = u * u + u * v + v * v;
        final int s = 2 * u + v;
        if (d > n || (!tail && d * s > n)) {
          break;
        }
        if (n % d == 0 && (n / d - s) % 3 == 0) {
          ++ways;
        }
      }
    }
    return ways;
  }

  /**
   * Construct the sequence for a given multiplier and number of representations.
   * @param m multiplier
   * @param ways required number of representations
   */
  protected A272381(final int m, final int ways) {
    super(1, FINITE, new Z[0]);
    // If p > m^2, then p cannot divide d: this would give 3x+2u+v <= m
    // but d <= (2u+v)^2. Thus d divides m and mp/d >= p > 2 sqrt(m).
    // Only the congruence remains, and p is 1 modulo 3.
    if (count(m, true) == ways) {
      throw new IllegalArgumentException();
    }
    final Fast prime = new Fast();
    for (int p = 7; p <= m * m; p += 6) {
      if (prime.isPrime(p) && count(m * p, false) == ways) {
        add(Z.valueOf(p));
      }
    }
  }

  /** Construct the sequence. */
  public A272381() {
    this(10, 2);
  }
}
