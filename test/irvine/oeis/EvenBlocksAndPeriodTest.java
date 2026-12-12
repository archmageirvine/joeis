package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a287.A287892;
import irvine.oeis.a398.A398771;
import irvine.oeis.a403.A403520;
import junit.framework.TestCase;

/**
 * Tests for unrooting, even block enumeration, and maximal-order periods.
 * @author Gregory Morse
 */
public class EvenBlocksAndPeriodTest extends TestCase {

  public void testGraphPrefixes() {
    final Sequence even = new A398771();
    for (final int value : new int[] {1, 1, 16, 841}) {
      assertEquals(Z.valueOf(value), even.next());
    }
    final Sequence cactus = new A287892();
    for (final int value : new int[] {1, 1, 1, 3, 7, 25}) {
      assertEquals(Z.valueOf(value), cactus.next());
    }
  }

  public void testLeastPeriod() {
    final Sequence seq = new A403520();
    for (int n = 1; n <= 80; ++n) {
      final int[] orders = new int[n];
      int max = 0;
      for (int x = 0; x < n; ++x) {
        if (Functions.GCD.i(x, n) == 1) {
          int a = x;
          int k = 1;
          while (a != 1 % n) {
            a = (a * x) % n;
            ++k;
          }
          orders[x] = k;
          max = Math.max(max, k);
        }
      }
      int p = 0;
      boolean periodic;
      do {
        ++p;
        periodic = true;
        for (int x = 0; x < n; ++x) {
          if ((orders[x] == max) != (orders[(x + p) % n] == max)) {
            periodic = false;
            break;
          }
        }
      } while (!periodic);
      assertEquals(Z.valueOf(p), seq.next());
    }
  }
}
