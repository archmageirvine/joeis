package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests exact direction and score constraints on small rectangles.
 * @author Gregory Morse
 */
public class MonotoneThreeByThreeScoreArrayTest extends TestCase {

  private static int score(final int entries, final int width, final int r, final int c, final boolean diagonal) {
    final int i = r * width + c;
    if (diagonal) {
      final int min = (entries >>> (i + 2) & entries >>> (i + width + 1) & entries >>> (i + 2 * width)) & 1;
      return (entries >>> i & 1) + (entries >>> (i + width + 1) & 1) + (entries >>> (i + 2 * width + 2) & 1) - min;
    }
    return Integer.bitCount(entries >>> i & 7) + Integer.bitCount(entries >>> (i + width) & 7)
      + Integer.bitCount(entries >>> (i + 2 * width) & 7);
  }

  private Z brute(final int h, final int w, final boolean anti, final boolean diagonal) {
    final int[][] s = new int[h - 2][w - 2];
    int total = 0;
    for (int b = 0; b < 1 << (h * w); ++b) {
      boolean ok = true;
      for (int r = 0; r < s.length && ok; ++r) {
        for (int c = 0; c < s[r].length && ok; ++c) {
          final int v = score(b, w, r, c, diagonal);
          ok = (c == 0 || s[r][c - 1] <= v) && (r == 0 || s[r - 1][c] <= v
            && (!anti || c + 1 == s[r].length || s[r - 1][c + 1] <= v));
          s[r][c] = v;
        }
      }
      if (ok) {
        ++total;
      }
    }
    return Z.valueOf(total);
  }

  public void testBruteForce() {
    final MonotoneThreeByThreeScoreArray sum = new MonotoneThreeByThreeScoreArray(1, 3, 3, 2, false, 17);
    final MonotoneThreeByThreeScoreArray diagonal = new MonotoneThreeByThreeScoreArray(1, 3, 3, 2, true, 12, -13);
    assertEquals(brute(4, 4, false, false), sum.matrixElement(4, 4));
    assertEquals(brute(4, 4, true, true), diagonal.matrixElement(4, 4));
    assertEquals(brute(4, 5, true, true), diagonal.matrixElement(4, 5));
    assertEquals(brute(5, 4, true, true), diagonal.matrixElement(5, 4));
  }
}
