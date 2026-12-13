package irvine.oeis.base;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.a169.A169911;
import irvine.oeis.a169.A169973;
import irvine.oeis.a283.A283192;
import irvine.oeis.a283.A283193;
import junit.framework.TestCase;

/**
 * Check digital-root products and the distinct carryless-sum rules.
 * @author Gregory Morse
 */
public class DigitalCarrylessTest extends TestCase {

  public void testDigitalRootProducts() {
    assertEquals(Z.valueOf(963), A169911.product(Z.valueOf(92), Z.valueOf(36)));
    assertEquals(Z.valueOf(999), A169911.product(Z.valueOf(99), Z.valueOf(99)));
    final A169911 primes = new A169911();
    for (final Z p : new Z[] {Z.THREE, Z.SIX, Z.TEN, Z.valueOf(11), Z.valueOf(12)}) {
      assertEquals(p, primes.next());
    }
  }

  public void testSubsetCounts() {
    final A169973 counts = new A169973();
    for (int n = 0; n <= 12; ++n) {
      long expected = 0;
      for (int mask = 0; mask < 1 << n; ++mask) {
        int units = 0;
        int tens = 0;
        for (int k = 1; k <= n; ++k) {
          if ((mask & (1 << (k - 1))) != 0) {
            units += k % 10;
            tens += k / 10;
          }
        }
        if (10 * (tens % 10) + units % 10 == n) {
          ++expected;
        }
      }
      assertEquals(Z.valueOf(expected), counts.next());
    }
  }

  public void testGreedyChoice() {
    final Set<Z> terms = new HashSet<>();
    final Set<Z> sums = new HashSet<>();
    final A283192 a = new A283192();
    final A283193 s = new A283193();
    Z total = Z.ZERO;
    for (int n = 1; n <= 200; ++n) {
      Z k = Z.ONE;
      while (terms.contains(k) || sums.contains(CarrylessDigitArithmetic.add(10, total, k))) {
        k = k.add(1);
      }
      total = CarrylessDigitArithmetic.add(10, total, k);
      terms.add(k);
      sums.add(total);
      assertEquals(k, a.next());
      assertEquals(total, s.next());
    }
  }
}
