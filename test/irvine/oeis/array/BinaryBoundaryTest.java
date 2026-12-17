package irvine.oeis.array;

import junit.framework.TestCase;

/**
 * Test binary boundary counts by scanning small boards.
 * @author Gregory Morse
 */
public class BinaryBoundaryTest extends TestCase {

  private int score(final int bits, final int n, final boolean horizontal, final boolean diagonal) {
    int score = 0;
    for (int i = 0; i < 3 * n; ++i) {
      final int color = (bits >>> i) & 1;
      for (int j = 0; j < 3 * n; ++j) {
        final int x = i % 3 - j % 3;
        final int y = i / 3 - j / 3;
        if (Math.abs(x) <= 1 && Math.abs(y) <= 1 && ((bits >>> j) & 1) != color
          && (x == 0 || (horizontal && y == 0) || x * y == -1 || (diagonal && x * y == 1))) {
          score += 1 - 2 * color;
          break;
        }
      }
    }
    return score;
  }

  public void testSmall() {
    for (int mode = 0; mode < 4; ++mode) {
      final boolean horizontal = (mode & 1) != 0;
      final boolean diagonal = (mode & 2) != 0;
      for (int excess = 0; excess <= 2; ++excess) {
        final BinaryBoundary seq = new BinaryBoundary(3, excess, horizontal, true, diagonal, true);
        for (int n = 1; n <= 4; ++n) {
          int count = 0;
          for (int b = 0; b < 1 << (3 * n); b += excess == 0 ? 2 : 1) {
            if (score(b, n, horizontal, diagonal) == excess) {
              ++count;
            }
          }
          assertEquals(count, seq.next().intValueExact());
        }
      }
    }
  }
}
