package irvine.math.group;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for iterated Euler totient preimages and cyclic unit groups.
 * @author Gregory Morse
 */
public class TotientPreimagesTest extends TestCase {

  public void testCyclic() {
    for (int n = 1; n <= 120; ++n) {
      int maxOrder = 0;
      int units = 0;
      for (int u = 0; u < n; ++u) {
        if (Functions.GCD.l(u, n) == 1) {
          ++units;
          int order = 0;
          int x = 1 % n;
          do {
            ++order;
            x = x * u % n;
          } while (x != 1 % n);
          maxOrder = Math.max(maxOrder, order);
        }
      }
      assertEquals("modulus " + n, units == maxOrder, TotientPreimages.hasGenerator(Z.valueOf(n)));
    }
  }

  public void testInverse() {
    // phi(k)^2 >= k/2, by the prime-power formula, so phi(phi(k)) <= 8 implies k <= 8*8^4.
    final int[] phi = new int[8 * 8 * 8 * 8 * 8 + 1];
    for (int k = 1; k < phi.length; ++k) {
      phi[k] = k;
    }
    for (int p = 2; p < phi.length; ++p) {
      if (phi[p] == p) {
        for (int k = p; k < phi.length; k += p) {
          phi[k] -= phi[k] / p;
        }
      }
    }
    for (int n = 1; n <= 8; ++n) {
      int count = 0;
      final TreeSet<Z> cyclic = new TreeSet<>();
      for (int k = 1; k < phi.length; ++k) {
        if (phi[phi[k]] == n) {
          ++count;
          if (TotientPreimages.hasGenerator(Z.valueOf(k))) {
            cyclic.add(Z.valueOf(k));
          }
        }
      }
      assertEquals(Z.valueOf(count), TotientPreimages.doubleTotientCount(Z.valueOf(n)));
      assertEquals(count != 0, TotientPreimages.isDoubleTotient(Z.valueOf(n)));
      assertEquals(cyclic, TotientPreimages.withGeneratorCount(Z.valueOf(n)));
    }
  }
}
