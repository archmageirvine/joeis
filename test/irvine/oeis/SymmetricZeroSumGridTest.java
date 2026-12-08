package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the compatible-pair transfer against literal symmetric grids.
 * @author Gregory Morse
 */
public class SymmetricZeroSumGridTest extends TestCase {

  private static boolean valid(final int[][] board, final int allowed) {
    for (int r = 0; r + 1 < board.length; ++r) {
      for (int c = 0; c + 1 < board.length; ++c) {
        int set = 0;
        int sum = 0;
        for (int i = r; i <= r + 1; ++i) {
          for (int j = c; j <= c + 1; ++j) {
            final int a = board[i][j];
            sum += a;
            set |= 1 << (a + 2);
          }
        }
        if (sum != 0 || (allowed & 1 << Integer.bitCount(set)) == 0) {
          return false;
        }
      }
    }
    return true;
  }

  private static long literal(final int[][] board, final int row, final int col,
                              final int bound, final int allowed) {
    if (row == board.length) {
      return valid(board, allowed) ? 1 : 0;
    }
    long count = 0;
    for (int value = -bound; value <= bound; ++value) {
      board[row][col] = value;
      board[col][row] = value;
      count += col + 1 == board.length
        ? literal(board, row + 1, row + 1, bound, allowed)
        : literal(board, row, col + 1, bound, allowed);
    }
    return count;
  }

  public void testLiteral() {
    for (final int[] rule : new int[][] {{3, 4}, {1, 3, 4}, {2, 3, 4}}) {
      int allowed = 0;
      for (final int d : rule) {
        allowed |= 1 << d;
      }
      for (int bound = 1; bound <= 2; ++bound) {
        final SymmetricZeroSumGrid grid = new SymmetricZeroSumGrid(bound, rule);
        for (int side = 1; side <= 3; ++side) {
          assertEquals(Z.valueOf(literal(new int[side][side], 0, 0, bound, allowed)), grid.square(side - 1));
        }
      }
    }
  }
}
