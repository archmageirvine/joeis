package irvine.oeis.a231;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Checks the diagonal-only counter against exhaustive small rectangles.
 * @author Gregory Morse
 */
public class DiagonalNeighborFamiliesTest extends TestCase {

  private static boolean valid(final int[] colors, final int rows, final int cols) {
    for (int r = 0; r < rows; ++r) {
      for (int c = 0; c < cols; ++c) {
        int degree = 0;
        int equal = 0;
        for (int i = -1; i <= 1; i += 2) {
          for (int j = -1; j <= 1; j += 2) {
            final int y = r + i;
            final int x = c + j;
            if (y >= 0 && y < rows && x >= 0 && x < cols) {
              ++degree;
              if (colors[r * cols + c] == colors[y * cols + x]) {
                ++equal;
              }
            }
          }
        }
        if (2 * equal > degree) {
          return false;
        }
      }
    }
    return true;
  }

  private static long count(final int[] colors, final int rows, final int cols, final int pos, final int used) {
    if (pos == colors.length) {
      return valid(colors, rows, cols) ? 1 : 0;
    }
    long result = 0;
    for (int c = 0; c <= Math.min(used, 2); ++c) {
      colors[pos] = c;
      result += count(colors, rows, cols, pos + 1, Math.max(used, c + 1));
    }
    return result;
  }

  public void testSmallRectangles() {
    final A231324 table = new A231324();
    for (int n = 1; n <= 3; ++n) {
      for (int k = 1; k <= 3; ++k) {
        assertEquals(Z.valueOf(count(new int[n * k], n, k, 0, 0)), table.matrixElement(n, k));
      }
    }
  }
}
