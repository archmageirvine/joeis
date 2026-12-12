package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import junit.framework.TestCase;

/**
 * Exhaustive tests of the strip boundary and occupied-degree rules.
 * @author Gregory Morse
 */
public class KingNeighborDegreeTest extends TestCase {

  private boolean at(final int board, final int width, final int row, final int col) {
    return (board & (1 << (row * width + col))) != 0;
  }

  private int direct(final int width, final int height, final Directions dirs, final int allowed) {
    int total = 0;
    for (int board = 0; board < 1 << (width * height); ++board) {
      boolean ok = true;
      for (int y = 0; ok && y < height; ++y) {
        for (int x = 0; ok && x < width; ++x) {
          if (at(board, width, y, x)) {
            int count = 0;
            for (int i = Math.max(0, y - 1); i <= Math.min(height - 1, y + 1); ++i) {
              for (int j = Math.max(0, x - 1); j <= Math.min(width - 1, x + 1); ++j) {
                if ((i != y || j != x) && (dirs == Directions.KING || (i == y || j == x)) && at(board, width, i, j)) {
                  ++count;
                }
              }
            }
            ok = (allowed & (1 << count)) != 0;
          }
        }
      }
      if (ok) {
        ++total;
      }
    }
    return total;
  }

  private void check(final int width, final Directions dirs, final int... allowed) {
    int mask = 0;
    for (final int count : allowed) {
      mask |= 1 << count;
    }
    final Sequence occupied = new KingNeighborArray(width, dirs, allowed);
    for (int height = 1; height <= 3; ++height) {
      assertEquals(Z.valueOf(direct(width, height, dirs, mask)), occupied.next());
    }
  }

  public void testBruteForce() {
    for (int width = 1; width <= 4; ++width) {
      for (final Directions dirs : new Directions[] {Directions.KING, Directions.VERTICAL}) {
        check(width, dirs, 0, 1, 3);
        check(width, dirs, 2, 4);
        check(width, dirs, 3, 5, 6);
        check(width, dirs, 0, 1, 2, 3, 4, 5, 6, 7, 8);
      }
    }
  }
}
