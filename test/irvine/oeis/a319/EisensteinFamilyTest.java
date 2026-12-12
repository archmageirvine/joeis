package irvine.oeis.a319;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.lattice.EisensteinSpiral;
import irvine.math.z.Z;
import irvine.oeis.EisensteinResidueUnits;
import irvine.oeis.a351.A351854;

import junit.framework.TestCase;

/**
 * Tests for Eisenstein divisor counts, residue units and lattice coordinates.
 * @author Gregory Morse
 */
public class EisensteinFamilyTest extends TestCase {

  public void testSieve() {
    final A319442 tau = new A319442();
    final SegmentedMultiplicativeSieve sieve = SegmentedMultiplicativeSieve.eisensteinDivisors(193, 2);
    for (final int start : new int[] {1, 983, 83945}) {
      sieve.sieve(start, 2);
      for (int k = 0; k < 193; ++k) {
        assertEquals(tau.a(Z.valueOf(start + 2L * k).square()), Z.valueOf(sieve.value(k)));
      }
    }
  }

  public void testUnits() {
    final A319445 size = new A319445();
    for (int n = 1; n <= 30; ++n) {
      final Z modulus = Z.valueOf(n);
      final Map<Z, Integer> torsion = new HashMap<>();
      Z exponent = Z.ONE;
      long unitCount = 0;
      for (int a = 0; a < n; ++a) {
        for (int b = 0; b < n; ++b) {
          if (Z.valueOf(a * a - a * b + b * b).gcd(modulus).isOne()) {
            int k = 0;
            int x = 1 % n;
            int y = 0;
            do {
              final int s = Math.floorMod(a * x - b * y, n);
              y = Math.floorMod(a * y + b * x - b * y, n);
              x = s;
              ++k;
            } while (x != 1 % n || y != 0);
            ++unitCount;
            exponent = exponent.lcm(Z.valueOf(k));
            if (Z.valueOf(k).isProbablePrime()) {
              torsion.merge(Z.valueOf(k), 1, Integer::sum);
            }
          }
        }
      }
      int rank = 0;
      for (final Z p : Jaguar.factor(exponent).toZArray()) {
        int primary = torsion.get(p) + 1;
        int r = 0;
        while (primary > 1) {
          assertEquals(0, primary % p.intValueExact());
          primary /= p.intValueExact();
          ++r;
        }
        rank = Math.max(rank, r);
      }
      assertEquals(Z.valueOf(unitCount), size.a(n));
      assertEquals(exponent, EisensteinResidueUnits.exponent(n));
      assertEquals(Z.valueOf(rank), EisensteinResidueUnits.rank(n));
    }
  }

  public void testAdjacent() {
    final A319442 tau = new A319442();
    final A351854 actual = new A351854();
    for (long k = 1; k <= 30000; ++k) {
      if (k % tau.a(k).longValueExact() == 0 && (k + 1) % tau.a(k + 1).longValueExact() == 0) {
        assertEquals(Z.valueOf(k), actual.next());
      }
    }
  }

  public void testSpiral() {
    final long[] norms = {0, 1, 1, 1, 1, 1, 1, 3, 4, 3, 4, 3, 4};
    for (int n = 0; n < norms.length; ++n) {
      assertEquals(norms[n], EisensteinSpiral.point(n).norm());
    }
  }
}
