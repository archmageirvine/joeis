package irvine.oeis.a064;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the exact inverse with the greedy definition of the forward permutation.
 * @author Gregory Morse
 */
public class ShiftedWythoffInverseTest extends TestCase {

  public void testGreedyPairs() {
    final A064579 inverse = new A064579();
    assertEquals(Z.TWO, inverse.a(1));
    assertEquals(Z.ONE, inverse.a(2));
    final Set<Integer> used = new HashSet<>();
    used.add(1);
    used.add(2);
    int p = 1;
    for (int k = 2; k <= 500; ++k) {
      while (used.contains(p)) {
        ++p;
      }
      final int q = p + k - 1;
      assertTrue(used.add(p));
      assertTrue(used.add(q));
      assertEquals(Z.valueOf(2L * k), inverse.a(p));
      assertEquals(Z.valueOf(2L * k - 1), inverse.a(q));
    }
  }

  public void testBeyondOldKeyCeiling() {
    final Z k = Z.ONE.shiftLeft(64);
    final Z lower = k.square().multiply(5).sqrt().add(k).divide2();
    final A064579 inverse = new A064579();
    assertEquals(k.multiply2().add(2), inverse.a(lower.add(2)));
    assertEquals(k.multiply2().add(1), inverse.a(lower.add(k).add(2)));
  }
}
