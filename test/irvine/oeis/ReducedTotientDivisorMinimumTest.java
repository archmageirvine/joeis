package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.group.ReducedTotientDivisorMinimum;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check minima for divisor counts of the reduced totient and half of it.
 * @author Gregory Morse
 */
public class ReducedTotientDivisorMinimumTest extends TestCase {

  public void testBruteForce() {
    final int limit = 20000;
    for (final boolean half : new boolean[] {false, true}) {
      final int[] minima = new int[24];
      for (int m = half ? 3 : 1; m <= limit; ++m) {
        final long lambda = Functions.CARMICHAEL_LAMBDA.l(m);
        final int divisors = Functions.SIGMA0.i(half ? lambda / 2 : lambda);
        if (divisors < minima.length && minima[divisors] == 0) {
          minima[divisors] = m;
        }
      }
      for (int n = 1; n < minima.length; ++n) {
        final Z observed = ReducedTotientDivisorMinimum.smallest(n, half);
        if (minima[n] == 0) {
          assertTrue(observed.compareTo(Z.valueOf(limit)) > 0);
        } else {
          assertEquals(Z.valueOf(minima[n]), observed);
        }
      }
    }
  }
}
