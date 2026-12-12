package irvine.math.zi;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.GaussianPrimeIterator;

import junit.framework.TestCase;

/**
 * Tests for Gaussian lattice counts and residue groups.
 * @author Gregory Morse
 */
public class GaussianResiduesTest extends TestCase {

  public void testDisk() {
    for (int n = 0; n < 200; ++n) {
      long count = 0;
      for (long a = -15; a <= 15; ++a) {
        for (long b = -15; b <= 15; ++b) {
          if (a * a + b * b <= n) {
            ++count;
          }
        }
      }
      assertEquals(Z.valueOf(count), GaussianLatticePoints.inDisk(n));
    }
  }

  public void testUnitGroups() {
    for (int n = 2; n <= 24; ++n) {
      final Z modulus = Z.valueOf(n);
      Z exponent = Z.ONE;
      final Map<Z, Integer> torsion = new HashMap<>();
      for (int a = 0; a < n; ++a) {
        for (int b = 0; b < n; ++b) {
          final Zi z = new Zi(a, b);
          if (z.abs().gcd(modulus).isOne()) {
            int k = 0;
            int x = 1;
            int y = 0;
            do {
              final int s = Math.floorMod(a * x - b * y, n);
              y = (a * y + b * x) % n;
              x = s;
              ++k;
            } while (x != 1 || y != 0);
            exponent = exponent.lcm(Z.valueOf(k));
            if (Z.valueOf(k).isProbablePrime()) {
              torsion.merge(Z.valueOf(k), 1, Integer::sum);
            }
          }
        }
      }
      int rank = 0;
      for (final Z p : Jaguar.factor(exponent).toZArray()) {
        int order = torsion.get(p) + 1;
        int r = 0;
        while (order > 1) {
          assertEquals(0, order % p.intValueExact());
          order /= p.intValueExact();
          ++r;
        }
        rank = Math.max(rank, r);
      }
      assertEquals(exponent, GaussianUnits.exponent(modulus));
      assertEquals(Z.valueOf(rank), GaussianUnits.rank(modulus));
    }
  }

  public void testPrimeOrdering() {
    final GaussianPrimeIterator it = new GaussianPrimeIterator(GaussianPrimeIterator.Sector.CLOSED_QUADRANT);
    for (final Zi expected : new Zi[] {new Zi(1, 1), new Zi(2, 1), new Zi(1, 2), new Zi(3), new Zi(0, 3), new Zi(3, 2)}) {
      assertEquals(expected, it.next());
    }
  }
}
