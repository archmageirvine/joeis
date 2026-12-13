package irvine.oeis.a266;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the least-unused choices with literal products and binary digits.
 * @author Gregory Morse
 */
public class GreedyProductExtensionsTest extends TestCase {

  private long xorProduct(final int a, final int b) {
    long t = 0;
    for (int j = 0; j < Integer.SIZE - 1; ++j) {
      if ((b & (1 << j)) != 0) {
        t ^= (long) a << j;
      }
    }
    return t;
  }

  public void testCarryFree() {
    final A266195 seq = new A266195();
    final A266196 inverse = new A266196();
    final Set<Integer> used = new HashSet<>();
    final int[] positions = new int[61];
    int previous = 1;
    int missing = positions.length - 1;
    for (int n = 1; n <= 2000 && missing != 0; ++n) {
      int k = 1;
      while (used.contains(k) || xorProduct(previous, k) != (long) previous * k) {
        ++k;
      }
      assertEquals(Z.valueOf(k), seq.next());
      assertTrue(used.add(k));
      if (k < positions.length) {
        positions[k] = n;
        --missing;
      }
      previous = k;
    }
    assertEquals(0, missing);
    for (int j = 1; j < positions.length; ++j) {
      assertEquals(Z.valueOf(positions[j]), inverse.next());
    }
  }

  public void testFibbinaryTriples() {
    final A266191 seq = new A266191();
    final Set<Integer> used = new HashSet<>();
    for (int n = 1; n <= 3; ++n) {
      assertEquals(Z.valueOf(n), seq.next());
      used.add(n);
    }
    int a = 2;
    int b = 3;
    for (int n = 4; n < 180; ++n) {
      int k = 1;
      while (used.contains(k) || Long.toBinaryString((long) a * b * k).contains("11")) {
        ++k;
      }
      assertEquals(Z.valueOf(k), seq.next());
      used.add(k);
      a = b;
      b = k;
    }
  }
}
