package irvine.factor.util;

import irvine.math.z.Z;
import irvine.oeis.a062.A062327;

import junit.framework.TestCase;

/**
 * Tests for segmented Gaussian divisor counts.
 * @author Gregory Morse
 */
public class GaussianDivisorCountSieveTest extends TestCase {

  public void testCounts() {
    final A062327 tau = new A062327();
    final GaussianDivisorCountSieve general = new GaussianDivisorCountSieve(95, 1);
    final GaussianDivisorCountSieve oddSquares = new GaussianDivisorCountSieve(95, 2);
    for (final int start : new int[] {1, 485, 2127, 19799}) {
      general.sieve(start, 1);
      oddSquares.sieve(start, 2);
      for (int k = 0; k < 95; ++k) {
        assertEquals(tau.a(start + k), Z.valueOf(general.count(k)));
        assertEquals(tau.a(Z.valueOf(start + 2L * k).square()), Z.valueOf(oddSquares.count(k)));
      }
    }
  }
}
