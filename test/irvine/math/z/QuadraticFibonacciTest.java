package irvine.math.z;

import junit.framework.TestCase;

/**
 * Check quadratic ranks and periods by direct modular iteration.
 * @author Gregory Morse
 */
public class QuadraticFibonacciTest extends TestCase {

  private static void check(final int coefficient, final int n) {
    int x = 0;
    int y = 1 % n;
    int period = 0;
    int rank = 0;
    do {
      final int next = (coefficient * y + x) % n;
      x = y;
      y = next;
      ++period;
      if (x == 0 && rank == 0) {
        rank = period;
      }
    } while (x != 0 || y != 1 % n);
    assertEquals(Z.valueOf(rank), QuadraticFibonacci.rank(coefficient, Z.valueOf(n), 1));
    assertEquals(Z.valueOf(period), QuadraticFibonacci.period(coefficient, Z.valueOf(n)));
    assertEquals(Z.valueOf(period / rank), QuadraticFibonacci.zeros(coefficient, Z.valueOf(n)));
  }

  public void testSmallModuli() {
    for (int k = 1; k <= 6; ++k) {
      for (int n = 1; n <= 80; ++n) {
        check(k, n);
      }
    }
    check(1, 128);
    check(3, 241);
    check(3, 241 * 241); // The period does not grow at this prime square.
    assertEquals(Z.ONE, QuadraticFibonacci.periodGrowth(3, Z.valueOf(241)));
  }
}
