package irvine.oeis.a351;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.a154.A154753;
import irvine.oeis.a154.A154754;
import junit.framework.TestCase;

/**
 * Tests for full and reduced Fibonacci recurrence periods.
 * @author Gregory Morse
 */
public class A351889Test extends TestCase {

  private static void shift(final int[] window, final int modulus) {
    int total = 0;
    for (final int term : window) {
      total += term;
    }
    System.arraycopy(window, 1, window, 0, window.length - 1);
    window[window.length - 1] = total % modulus;
  }

  public void testFullPeriods() {
    for (int n = 1; n <= 6; ++n) {
      for (int m = 1; m <= 11; ++m) {
        final int[] seed = new int[n];
        seed[n - 1] = 1 % m;
        final int[] window = seed.clone();
        int k = 0;
        do {
          shift(window, m);
          ++k;
        } while (!Arrays.equals(window, seed));
        assertEquals(Z.valueOf(k), A351889.period(n, m));
      }
    }
  }

  public void testReducedPeriods() {
    final A000040 primes = new A000040();
    final A154753 reduced = new A154753();
    final A154754 ratio = new A154754();
    for (int i = 0; i < 10; ++i) {
      final int p = primes.next().intValueExact();
      final int[] window = {0, 0, 1};
      int k = 0;
      do {
        shift(window, p);
        ++k;
      } while (window[0] != 0 || window[1] != 0);
      assertEquals(Z.valueOf(k), reduced.next());
      assertEquals(A351889.period(3, p).divide(k), ratio.next());
    }
  }
}
