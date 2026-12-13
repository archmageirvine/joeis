package irvine.oeis.a190;

import irvine.math.z.Z;
import irvine.oeis.QuotientWalks;

import junit.framework.TestCase;

/**
 * Tests for Euclidean-quotient words.
 * @author Gregory Morse
 */
public class QuotientWalksTest extends TestCase {

  private long count(final int steps, final int bound, final int previous, final int sum) {
    if (steps == 0) {
      return sum == 0 ? 1 : 0;
    }
    long total = 0;
    for (int b = -bound; b <= bound; ++b) {
      if (b != 0) {
        final int r = (previous % b + Math.abs(b)) % Math.abs(b);
        total += count(steps - 1, bound, b, sum + (previous - r) / b);
      }
    }
    return total;
  }

  public void testBruteForce() {
    for (int bound = 1; bound <= 4; ++bound) {
      final QuotientWalks walks = new QuotientWalks(bound);
      for (int steps = 0; steps <= 4; ++steps) {
        long expected = 0;
        for (int start = -bound; start <= bound; ++start) {
          if (start != 0) {
            expected += count(steps, bound, start, 0);
          }
        }
        assertEquals(Z.valueOf(expected), walks.count(steps));
      }
    }
  }
}
