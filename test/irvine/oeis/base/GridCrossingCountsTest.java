package irvine.oeis.base;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests grid-crossing transfers against direct binary-board enumeration.
 * @author Gregory Morse
 */
public class GridCrossingCountsTest extends TestCase {

  private static final int[] DR = {0, 0, 1, -1};
  private static final int[] DC = {1, -1, 0, 0};

  private boolean crosses(final int mask, final int rows, final int cols, final boolean horizontal,
                          final boolean corners, final boolean downward) {
    int reached = horizontal ? 0 : (1 << cols) - 1;
    if (horizontal) {
      for (int r = 0; r < rows; ++r) {
        reached |= 1 << (r * cols);
      }
    } else if (corners) {
      reached = 1 << (cols - 1);
    }
    reached &= mask;
    int pending = reached;
    while (pending != 0) {
      final int cell = Integer.numberOfTrailingZeros(pending);
      pending &= pending - 1;
      final int r = cell / cols;
      final int c = cell % cols;
      if (horizontal ? c == cols - 1 : r == rows - 1 && (!corners || c == 0)) {
        return true;
      }
      for (int d = 0; d < (downward ? 3 : DR.length); ++d) {
        final int y = r + DR[d];
        final int x = c + DC[d];
        if (y >= 0 && y < rows && x >= 0 && x < cols) {
          final int bit = 1 << (y * cols + x);
          if ((mask & ~reached & bit) != 0) {
            reached |= bit;
            pending |= bit;
          }
        }
      }
    }
    return false;
  }

  private void compare(final int rows, final int cols) {
    final int all = (1 << (rows * cols)) - 1;
    int both = 0;
    int onlyOne = 0;
    int neither = 0;
    int neitherAxis = 0;
    int ones = 0;
    int corners = 0;
    int downward = 0;
    for (int mask = 0; mask <= all; ++mask) {
      final boolean one = crosses(mask, rows, cols, false, false, false);
      final boolean zero = crosses(all ^ mask, rows, cols, false, false, false);
      if (one) {
        ++ones;
        if (zero) {
          ++both;
        } else {
          ++onlyOne;
        }
      } else if (!zero) {
        ++neither;
        if (!crosses(mask, rows, cols, true, false, false) && !crosses(all ^ mask, rows, cols, true, false, false)) {
          ++neitherAxis;
        }
      }
      if (crosses(mask, rows, cols, false, true, false)) {
        ++corners;
      }
      if (crosses(mask, rows, cols, false, false, true)) {
        ++downward;
      }
    }
    assertEquals(Z.valueOf(both), GridCrossingCounts.count(rows, cols, GridCrossingCounts.Mode.BOTH));
    assertEquals(Z.valueOf(onlyOne), GridCrossingCounts.count(rows, cols, GridCrossingCounts.Mode.ONLY_ONES));
    assertEquals(Z.valueOf(neither), GridCrossingCounts.count(rows, cols, GridCrossingCounts.Mode.NEITHER));
    assertEquals(Z.valueOf(neitherAxis), GridCrossingCounts.count(rows, cols, GridCrossingCounts.Mode.NEITHER_AXIS));
    assertEquals(Z.valueOf(ones), GridCrossingCounts.count(rows, cols, GridCrossingCounts.Mode.ONES));
    assertEquals(Z.valueOf(corners), GridCrossingCounts.count(rows, cols, GridCrossingCounts.Mode.CORNERS));
    assertEquals(Z.valueOf(downward), GridCrossingCounts.count(rows, cols, GridCrossingCounts.Mode.DOWNWARD));
  }

  public void testRectangles() {
    for (int r = 1; r <= 4; ++r) {
      for (int c = 1; c <= 4; ++c) {
        compare(r, c);
      }
    }
  }

  public void testTwoColorDecomposition() {
    final int rows = 6;
    final int cols = 8;
    final Z both = GridCrossingCounts.count(rows, cols, GridCrossingCounts.Mode.BOTH);
    final Z only = GridCrossingCounts.count(rows, cols, GridCrossingCounts.Mode.ONLY_ONES);
    final Z neither = GridCrossingCounts.count(rows, cols, GridCrossingCounts.Mode.NEITHER);
    assertEquals(Z.ONE.shiftLeft(rows * cols), both.add(only.multiply2()).add(neither));
    assertEquals(GridCrossingCounts.count(rows, cols, GridCrossingCounts.Mode.ONES), both.add(only));
  }
}
