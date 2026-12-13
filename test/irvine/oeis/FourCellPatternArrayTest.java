package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests four-cell pattern counts and direction under transposition.
 * @author Gregory Morse
 */
public class FourCellPatternArrayTest extends TestCase {

  private static int digit(final int grid, final int r, final int c, final int w) {
    return grid >>> (r * w + c) & 1;
  }

  private static boolean contains(final int grid, final int h, final int w, final String word, final int dr, final int dc) {
    for (int r = 0; r < h; ++r) {
      for (int c = 0; c < w; ++c) {
        if (r + 3 * dr < h && c + 3 * dc >= 0 && c + 3 * dc < w) {
          int t = 0;
          while (t < 4 && digit(grid, r + t * dr, c + t * dc, w) == word.charAt(t) - '0') {
            ++t;
          }
          if (t == 4) {
            return true;
          }
        }
      }
    }
    return false;
  }

  private static Z brute(final int h, final int w) {
    long count = 0;
    for (int n = 0; n < 1 << (h * w); ++n) {
      if (!contains(n, h, w, "0011", 0, 1) && !contains(n, h, w, "0111", 1, 0)
        && !contains(n, h, w, "0001", 1, -1)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }

  public void testDirectedPatterns() {
    final FourCellPatternArray a = new FourCellPatternArray(1, 1, 1, 2, "0011", "0111", "", "0001");
    assertEquals(brute(4, 4), a.matrixElement(4, 4));
    assertEquals(brute(4, 5), a.matrixElement(4, 5));
    assertEquals(brute(5, 4), a.matrixElement(5, 4));
  }

  public void testPublishedFourLetterAvoidance() {
    final FourCellPatternArray a = new FourCellPatternArray(1, 1, 1, 2, "1001", "1001", "1001", "1001");
    assertEquals(Z.valueOf(36626), a.matrixElement(4, 4));
    assertEquals(Z.valueOf(390721), a.matrixElement(5, 4));
  }

  public void testMonotoneMedians() {
    final StringBuilder forbidden = new StringBuilder();
    for (int word = 0; word < 16; ++word) {
      // The binary median is determined by the number of set bits.
      if (Integer.bitCount(word >>> 1) >= 2 && Integer.bitCount(word & 7) < 2) {
        if (forbidden.length() > 0) {
          forbidden.append(' ');
        }
        for (int k = 3; k >= 0; --k) {
          forbidden.append((word >>> k) & 1);
        }
      }
    }
    final String words = forbidden.toString();
    final FourCellPatternArray a = new FourCellPatternArray(1, 1, 1, 2, words, words, "", "");
    assertEquals(Z.valueOf(512), a.matrixElement(3, 3));
    assertEquals(Z.valueOf(2744), a.matrixElement(4, 3));
    assertEquals(Z.valueOf(23096), a.matrixElement(4, 4));
  }
}
