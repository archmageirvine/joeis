package irvine.oeis;

import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import junit.framework.TestCase;

/**
 * Test independent-set partitions by direct restricted growth enumeration.
 * @author Gregory Morse
 */
public class GridColorPartitionsTest extends TestCase {

  private long count(final int[] grid, final int w, final Board board, final int i, final int used) {
    if (i == grid.length) {
      return 1;
    }
    final int r = i / w;
    final int c = i % w;
    if (board != Board.ALL && ((r + c) % 2 == 0) != (board == Board.EVEN)) {
      grid[i] = -1;
      return count(grid, w, board, i + 1, used);
    }
    long sum = 0;
    for (int color = 0; color <= used; ++color) {
      boolean ok = true;
      for (int j = 0; j < i; ++j) {
        final int dr = r - j / w;
        final int dc = c - j % w;
        if (grid[j] == color && ((dr == 0 && dc == (board == Board.ALL ? 1 : 2)) || (dr == 1 && dc == -1))) {
          ok = false;
          break;
        }
      }
      if (ok) {
        grid[i] = color;
        sum += count(grid, w, board, i + 1, Math.max(used, color + 1));
      }
    }
    return sum;
  }

  public void testColorings() {
    for (final Board board : Board.values()) {
      final GridColorPartitions g = new GridColorPartitions(board, Directions.HORIZONTAL_ANTIDIAGONAL);
      for (int h = 0; h <= 3; ++h) {
        for (int w = 1; w <= 3; ++w) {
          assertEquals(count(new int[w * h], w, board, 0, 0), g.matrixElement(h, w).longValueExact());
        }
      }
    }
  }
}
