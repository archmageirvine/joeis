package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.BlockConstraintArray.Rule;

import junit.framework.TestCase;

public class NormalizedBlockArrayTest extends TestCase {

  private static boolean valid(final int bits, final int height, final int width) {
    for (int r = 0; r < height - 1; ++r) {
      for (int c = 0; c < width - 1; ++c) {
        final int top = bits >>> (r * width + c);
        final int count = Integer.bitCount(top & 3) + Integer.bitCount((top >>> width) & 3);
        if (count == 2) {
          return false;
        }
      }
    }
    return true;
  }

  public void testColorComplementOrbits() {
    final BlockConstraintArray array = new BlockConstraintArray(1, 2, 2, 2, Rule.SUM, false, 0, 1, 3, 4);
    for (int h = 2; h <= 3; ++h) {
      for (int w = 2; w <= 4; ++w) {
        int count = 0;
        for (int bits = 0; bits < 1 << (h * w); bits += 2) {
          if (valid(bits, h, w)) {
            ++count;
          }
        }
        assertEquals(Z.valueOf(count), array.matrixElement(h, w).divide2());
      }
    }
  }
}
