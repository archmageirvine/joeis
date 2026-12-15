package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test the monochromatic line counts.
 * @author Gregory Morse
 */
public class MonochromaticLineArrayTest extends TestCase {

  private boolean same(final int b, final int mask) {
    return (b & mask) == 0 || (b & mask) == mask;
  }

  public void testBinary() {
    for (final boolean both : new boolean[] {false, true}) {
      final int[] counts = new int[9];
      // Four rows of three bits, fixing the first bit to zero.
      for (int b = 0; b < 4096; b += 2) {
        int first = -1;
        for (int shift = 0; shift <= 3; shift += 3) {
          int lines = both && same(b >> shift, 84) ? 1 : 0;
          for (final int mask : new int[] {7, 56, 448, 73, 146, 292, 273}) {
            if (same(b >> shift, mask)) {
              ++lines;
            }
          }
          if (first == lines) {
            ++counts[lines];
          }
          first = lines;
        }
      }
      for (int i = 0; i < counts.length; ++i) {
        final MonochromaticLineArray array = new MonochromaticLineArray(2, both, i, i);
        assertEquals(Z.valueOf(counts[i]), array.matrixElement(1, 2));
        assertEquals(Z.valueOf(counts[i]), array.matrixElement(2, 1));
      }
    }
  }

  public void testUnrestricted() {
    // Partitions into at most three blocks.
    assertEquals(Z.valueOf(88574), new MonochromaticLineArray(3, true, 0, 8).matrixElement(2, 1));
  }
}
