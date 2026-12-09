package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for the fixed 3 by 3 sum recurrence.
 * @author Gregory Morse
 */
public class ConstantThreeByThreeSumArrayTest extends TestCase {

  private int window(final int entries, final int width, final int i, final int j) {
    int total = 0;
    for (int r = 0; r < 3; ++r) {
      total += Integer.bitCount(entries >>> ((i + r) * width + j) & 7);
    }
    return total;
  }

  public void testBruteForce() {
    for (int width = 3; width <= 4; ++width) {
      final int[] counts = new int[10];
      for (int bits = 0; bits < 1 << (4 * width); ++bits) {
        final int first = window(bits, width, 0, 0);
        boolean ok = true;
        for (int i = 0; i < 2; ++i) {
          for (int j = 0; j + 2 < width; ++j) {
            ok &= window(bits, width, i, j) == first;
          }
        }
        if (ok) {
          ++counts[first];
        }
      }
      for (int s = 0; s < counts.length; ++s) {
        final ConstantThreeByThreeSumArray seq = new ConstantThreeByThreeSumArray(1, 3, 3, 2, s);
        assertEquals(Z.valueOf(counts[s]), seq.matrixElement(4, width));
        assertEquals(Z.valueOf(counts[s]), seq.matrixElement(width, 4));
      }
    }
  }
}
