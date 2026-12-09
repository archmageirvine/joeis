package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.IntervalTriangleArray.Condition;
import junit.framework.TestCase;

/**
 * Tests triangle counts with independent small-array enumeration.
 * @author Gregory Morse
 */
public class IntervalTriangleArrayTest extends TestCase {

  private long brute(final int[][] board, final int q, final Condition condition, final int row, final int col) {
    if (row < 0) {
      if (condition == Condition.SAME_AVERAGE) {
        final int top = board[0][0];
        for (final int[] r : board) {
          int sum = 0;
          for (final int v : r) {
            sum += v;
          }
          if (sum != r.length * top) {
            return 0;
          }
        }
      }
      return 1;
    }
    if (col > row) {
      return brute(board, q, condition, row - 1, 0);
    }
    final boolean bottom = row + 1 == board.length;
    final int a = bottom ? 0 : board[row + 1][col];
    final int b = bottom ? q - 1 : board[row + 1][col + 1];
    long count = 0;
    for (int v = Math.min(a, b); v <= Math.max(a, b); ++v) {
      if (condition != Condition.UNEQUAL || col == 0 || v != board[row][col - 1]) {
        board[row][col] = v;
        count += brute(board, q, condition, row, col + 1);
      }
    }
    return count;
  }

  public void testBruteForce() {
    for (final Condition condition : Condition.values()) {
      final IntervalTriangleArray array = new IntervalTriangleArray(1, 1, 1, condition);
      for (int q = 2; q <= 5; ++q) {
        for (int n = 1; n <= 4; ++n) {
          final int[][] board = new int[n][];
          for (int r = 0; r < n; ++r) {
            board[r] = new int[r + 1];
          }
          assertEquals(Z.valueOf(brute(board, q, condition, n - 1, 0)), array.matrixElement(n, q - 1));
        }
      }
    }
  }

  public void testPublishedExamples() {
    assertEquals(Z.valueOf(3778867), new IntervalTriangleArray(1, 1, 1, Condition.NONE).matrixElement(6, 2));
    assertEquals(Z.valueOf(211760), new IntervalTriangleArray(1, 1, 1, Condition.UNEQUAL).matrixElement(6, 2));
    assertEquals(Z.valueOf(17213), new IntervalTriangleArray(1, 1, 1, Condition.SAME_AVERAGE).matrixElement(6, 2));
  }
}
