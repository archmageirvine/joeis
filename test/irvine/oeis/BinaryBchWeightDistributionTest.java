package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the weight distributions against literal syndromes in small fields.
 * @author Gregory Morse
 */
public class BinaryBchWeightDistributionTest extends TestCase {

  private static void check(final int degree, final int primitive, final int k, final int distance, final boolean extended) {
    final int size = 1 << degree;
    final int n = size - 1;
    final int[] powers = new int[n];
    powers[0] = 1;
    for (int i = 1; i < n; ++i) {
      final int x = powers[i - 1] << 1;
      powers[i] = (x & size) == 0 ? x : x ^ primitive;
    }
    final int[] counts = new int[n + (extended ? 2 : 1)];
    for (int word = 0; word < 1 << n; ++word) {
      boolean valid = true;
      for (int root = 1; root < distance && valid; ++root) {
        int value = 0;
        for (int r = word; r != 0; r &= r - 1) {
          value ^= powers[root * Integer.numberOfTrailingZeros(r) % n];
        }
        valid = value == 0;
      }
      if (valid) {
        final int w = Integer.bitCount(word);
        ++counts[w + (extended ? w & 1 : 0)];
      }
    }
    final BinaryBchWeightDistribution seq = new BinaryBchWeightDistribution(counts.length - 1, k);
    for (final int count : counts) {
      assertEquals(Z.valueOf(count), seq.next());
    }
    assertNull(seq.next());
  }

  public void testCyclic() {
    check(3, 11, 4, 3, false);
    check(4, 19, 5, 7, false);
    check(4, 19, 7, 5, false);
    check(4, 19, 11, 3, false);
  }

  public void testExtended() {
    check(3, 11, 4, 3, true);
    check(4, 19, 7, 5, true);
    check(4, 19, 11, 3, true);
    check(4, 19, 15, 1, true);
  }
}
