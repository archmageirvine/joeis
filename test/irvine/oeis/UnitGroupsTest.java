package irvine.oeis;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.group.TwoFactorUnitGroups;
import irvine.math.group.UnitGroup;
import irvine.math.group.UnitSquareCosets;
import irvine.math.z.Z;
import irvine.oeis.a272.A272592;
import irvine.oeis.a305.A305236;
import irvine.oeis.a328.A328412;
import junit.framework.TestCase;

/**
 * Independent finite checks for the unit group families.
 * @author Gregory Morse
 */
public class UnitGroupsTest extends TestCase {

  public void testTwoFactorGroupCounts() {
    final int[] counts = TwoFactorUnitGroups.counts(500);
    final A328412 exact = new A328412();
    for (int n = 1; n < counts.length; ++n) {
      assertEquals(exact.next().intValueExact(), counts[n]);
    }
  }

  private static List<Integer> units(final int n) {
    final List<Integer> units = new ArrayList<>();
    for (int x = 0; x < n; ++x) {
      if (Functions.GCD.i(x, n) == 1) {
        units.add(x);
      }
    }
    return units;
  }

  public void testOrderDistribution() {
    for (int n = 1; n <= 80; ++n) {
      final List<Z> factors = UnitGroup.invariantFactors(Z.valueOf(n));
      final int[] histogram = new int[n + 1];
      for (final int x : units(n)) {
        int p = x;
        int k = 1;
        while (p != 1 % n) {
          p = p * x % n;
          ++k;
        }
        ++histogram[k];
      }
      for (int k = 1; k <= n; ++k) {
        assertEquals(histogram[k], UnitGroup.elementsOfOrder(factors, Z.valueOf(k)).intValueExact());
      }
    }
  }

  public void testCosetRepresentatives() {
    for (int n = 1; n <= 80; ++n) {
      final List<Integer> units = units(n);
      final Set<Integer> seen = new HashSet<>();
      final List<Z> representatives = new ArrayList<>();
      for (final int a : units) {
        if (seen.add(a)) {
          representatives.add(Z.valueOf(a));
          for (final int b : units) {
            seen.add(a * b * b % n);
          }
        }
      }
      assertEquals(representatives, UnitSquareCosets.representatives(Z.valueOf(n)));
      assertEquals(units.size(), seen.size());
    }
  }

  public void testRankEnumeration() {
    final Sequence sequence = new A272592();
    for (int n = 1; n < 180; ++n) {
      int involutions = 0;
      for (final int a : units(n)) {
        if (a * a % n == 1 % n) {
          ++involutions;
        }
      }
      if (involutions == 4) {
        assertEquals(n, sequence.next().intValueExact());
      }
    }
  }

  public void testEqualFactors() {
    final Sequence sequence = new A305236();
    for (int n = 1; n < 3000; ++n) {
      final List<Z> factors = UnitGroup.invariantFactors(Z.valueOf(n));
      if (factors.size() == 2 && factors.get(0).equals(factors.get(1))) {
        assertEquals(n, sequence.next().intValueExact());
      }
    }
  }
}
