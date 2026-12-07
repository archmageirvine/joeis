package irvine.oeis;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.a240.A240751;
import junit.framework.TestCase;

/**
 * Literal factorial valuation checks for the greedy repunit inversion.
 * @author Gregory Morse
 */
public class FactorialExponentTest extends TestCase {

  private static long valuation(long k, final long p) {
    long sum = 0;
    while ((k /= p) > 0) {
      sum += k;
    }
    return sum;
  }

  public void testFirstAttainment() {
    final A240751 seq = new A240751();
    final Fast primes = new Fast();
    for (int n = 1; n <= 80; ++n) {
      int k = 1;
      long p;
      do {
        ++k;
        p = 2;
        while (p <= k && valuation(k, p) != n) {
          p = primes.nextPrime(p);
        }
      } while (p > k);
      assertEquals(Z.valueOf(k), seq.next());
      assertEquals(Z.valueOf(p), seq.exponentPrime());
    }
  }
}
