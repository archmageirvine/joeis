package irvine.math.z;

import java.util.Arrays;

import junit.framework.TestCase;

/**
 * Tests for least modular periods.
 * @author Gregory Morse
 */
public class LinearRecurrencePeriodTest extends TestCase {

  private static void check(final int[] coefficients, final int[] seed) {
    final LinearRecurrencePeriod test = new LinearRecurrencePeriod(coefficients, seed);
    for (int m = 1; m <= 25; ++m) {
      final int[] initial = new int[seed.length];
      for (int j = 0; j < seed.length; ++j) {
        initial[j] = seed[j] % m;
      }
      final int[] state = initial.clone();
      long expected = 0;
      do {
        int next = 0;
        for (int j = 0; j < seed.length; ++j) {
          next += state[j] * coefficients[j];
        }
        System.arraycopy(state, 1, state, 0, seed.length - 1);
        state[seed.length - 1] = next % m;
        ++expected;
      } while (!Arrays.equals(initial, state));
      assertEquals(Z.valueOf(expected), test.period(Z.valueOf(m)));
    }
  }

  public void testPeriod() {
    check(new int[] {1}, new int[] {1});
    check(new int[] {1, 1, 0}, new int[] {0, 2, 3});
    check(new int[] {1, 1, 1}, new int[] {3, 1, 3});
    check(new int[] {1, 1, 1, 1}, new int[] {4, 1, 3, 7});
    check(new int[] {1, 0, 1}, new int[] {1, 1, 1});
  }

  public void testLargeModulus() {
    final LinearRecurrencePeriod recurrence = new LinearRecurrencePeriod(new int[] {1, 0}, new int[] {0, 1});
    assertEquals(Z.TWO, recurrence.period(Z.THREE.pow(20)));
  }
}
