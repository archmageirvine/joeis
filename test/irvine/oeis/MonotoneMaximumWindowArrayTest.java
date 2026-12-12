package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Checks compact threshold profiles against direct sliding maxima.
 * @author Gregory Morse
 */
public class MonotoneMaximumWindowArrayTest extends TestCase {

  private static boolean line(final int board, final int start, final int stride, final int len, final int window) {
    int previous = 0;
    for (int j = 0; j + window <= len; ++j) {
      int max = 0;
      for (int t = 0; t < window; ++t) {
        max |= board >>> (start + (j + t) * stride) & 1;
      }
      if (max < previous) {
        return false;
      }
      previous = max;
    }
    return true;
  }

  private static boolean valid(final int board, final int h, final int w, final int window) {
    for (int r = 0; r < h; ++r) {
      if (!line(board, r * w, 1, w, window)) {
        return false;
      }
    }
    for (int c = 0; c < w; ++c) {
      if (!line(board, c, w, h, window)) {
        return false;
      }
    }
    return true;
  }

  public void testAllSmallBinaryRectangles() {
    for (int window = 2; window <= 3; ++window) {
      final MonotoneMaximumWindowArray seq = new MonotoneMaximumWindowArray(1, 1, 1, 2, window);
      for (int h = 1; h <= 4; ++h) {
        for (int w = 1; w <= 4; ++w) {
          long count = 0;
          for (int board = 0; board < 1 << (h * w); ++board) {
            if (valid(board, h, w, window)) {
              ++count;
            }
          }
          assertEquals(h + "x" + w, Z.valueOf(count), seq.matrixElement(h, w));
        }
      }
    }
  }

  public void testPublishedTernaryRectangles() {
    final MonotoneMaximumWindowArray seq = new MonotoneMaximumWindowArray(1, 1, 1, 3, 2);
    assertEquals(Z.valueOf(2704), seq.matrixElement(2, 4));
    assertEquals(Z.valueOf(71610), seq.matrixElement(3, 4));
    assertEquals(Z.valueOf(1690656), seq.matrixElement(4, 4));
  }
}
