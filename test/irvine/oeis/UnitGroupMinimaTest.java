package irvine.oeis;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.group.MinimumUnitGroupModulus;
import irvine.math.group.ReducedTotientRange;
import irvine.math.group.UnitGroup;
import irvine.math.z.Z;
import irvine.oeis.a181.A181189;
import irvine.oeis.a181.A181566;
import irvine.oeis.a302.A302099;
import irvine.oeis.a396.A396684;
import irvine.oeis.a400.A400856;
import junit.framework.TestCase;

/**
 * Small independent checks for the unit-group enumeration families.
 * @author Gregory Morse
 */
public class UnitGroupMinimaTest extends TestCase {

  public void testSmallPreimages() {
    for (int n = 1; n <= 200; ++n) {
      final Z modulus = Z.valueOf(n);
      final Set<Integer> squares = new HashSet<>();
      for (int j = 0; j < n; ++j) {
        if (Functions.GCD.i(j, n) == 1) {
          squares.add(j * j % n);
        }
      }
      final Z count = Z.valueOf(squares.size());
      final Z exponent = UnitGroup.invariantFactors(modulus).stream().reduce((a, b) -> b).orElse(Z.ONE);
      assertTrue(ReducedTotientRange.contains(exponent));
      assertTrue(ReducedTotientRange.containsSquareCount(count));
      assertTrue(ReducedTotientRange.squareCountPreimages(count, false).contains(modulus));
      boolean cyclic = false;
      for (final int j : squares) {
        int power = 1 % n;
        int order = 0;
        do {
          power = power * j % n;
          ++order;
        } while (power != 1 % n);
        cyclic |= order == squares.size();
      }
      assertEquals(cyclic, ReducedTotientRange.squareCountPreimages(count, true).contains(modulus));
    }
    assertFalse(ReducedTotientRange.contains(Z.valueOf(14)));
    assertFalse(ReducedTotientRange.contains(Z.valueOf(21)));
    assertEquals(Z.ONE, new A396684().next());
    assertEquals(Z.ONE, new A400856().next());
  }

  public void testMinima() {
    final Sequence factor = new A302099();
    for (int t = 2; t <= 12; t += 2) {
      final Z order = Z.valueOf(t);
      final Z single = factor.next();
      final Z doubled = MinimumUnitGroupModulus.doubleSubgroup(order);
      Z first = null;
      Z second = null;
      for (long m = 1; second == null; ++m) {
        final Z modulus = Z.valueOf(m);
        final List<Z> factors = UnitGroup.invariantFactors(modulus);
        if (first == null && factors.contains(order)) {
          first = modulus;
        }
        if (factors.stream().filter(f -> f.mod(order).isZero()).count() >= 2) {
          second = modulus;
        }
        assertTrue(modulus.compareTo(doubled) <= 0);
      }
      assertEquals(first, single);
      assertEquals(second, doubled);
    }
  }

  public void testGroupIdentification() {
    final List<Z> guarantee = new ArrayList<>();
    final List<Z> majority = new ArrayList<>();
    final Sequence a = new A181189();
    final Sequence b = new A181566();
    for (int n = 1; n <= 8; ++n) {
      guarantee.add(a.next());
      majority.add(b.next());
    }
    assertEquals(List.of(Z.ZERO, Z.ZERO, Z.ZERO, Z.THREE, Z.ZERO, Z.ZERO, Z.ZERO, Z.FIVE), guarantee);
    assertEquals(List.of(Z.ZERO, Z.ZERO, Z.ZERO, Z.TWO, Z.ZERO, Z.ZERO, Z.ZERO, Z.FOUR), majority);
  }
}
