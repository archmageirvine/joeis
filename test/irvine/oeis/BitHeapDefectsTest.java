package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class BitHeapDefectsTest extends TestCase {

  private void check(final boolean ancestors) {
    final BitHeapDefects heaps = new BitHeapDefects(ancestors, Integer.MAX_VALUE);
    final BitHeapDefects one = new BitHeapDefects(ancestors, 1);
    for (int n = 0; n <= 10; ++n) {
      final int[] counts = new int[n * n + 2];
      for (int mask = 0; mask < 1 << n; ++mask) {
        int defects = 0;
        for (int i = 2; i <= n; ++i) {
          for (int j = i / 2; j > 0; j = ancestors ? j / 2 : 0) {
            if (((mask >> (i - 1)) & 1) > ((mask >> (j - 1)) & 1)) {
              ++defects;
            }
          }
        }
        ++counts[defects];
      }
      for (int k = 0; k < counts.length; ++k) {
        assertEquals(Z.valueOf(counts[k]), heaps.row(n).coeff(k));
      }
      assertEquals(Z.valueOf(counts[1]), one.row(n).coeff(1));
    }
  }

  public void testDefects() {
    check(false);
    check(true);
  }
}
