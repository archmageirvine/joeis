package irvine.oeis.a258;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a147.A147655;
import junit.framework.TestCase;

/**
 * Tests for prime-weighted distinct partitions.
 * @author Gregory Morse
 */
public class A258323Test extends TestCase {

  private Z brute(final int total, final int parts, final int min) {
    if (parts == 0) {
      return total == 0 ? Z.ONE : Z.ZERO;
    }
    Z count = Z.ZERO;
    for (int p = min; p * parts <= total; ++p) {
      count = count.add(brute(total - p, parts - 1, p + 1).multiply(Functions.PRIME.z(p)));
    }
    return count;
  }

  public void testBruteForce() {
    final A258323 triangle = new A258323();
    for (int n = 0; n <= 24; ++n) {
      for (int k = 0; k <= 8; ++k) {
        assertEquals(brute(n, k, 1), triangle.a(n, k));
      }
    }
  }

  public void testRowSums() {
    final A258323 triangle = new A258323();
    final A147655 sums = new A147655();
    for (int n = 0; n <= 40; ++n) {
      Z sum = Z.ZERO;
      for (int k = 0; k * (k + 1) <= 2 * n; ++k) {
        sum = sum.add(triangle.a(n, k));
      }
      assertEquals(sums.next(), sum);
    }
  }
}
