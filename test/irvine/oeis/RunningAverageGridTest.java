package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.RunningAverageGrid.Condition;
import junit.framework.TestCase;

/**
 * Tests the running-average transfer against literal small-array enumeration.
 * @author Gregory Morse
 */
public class RunningAverageGridTest extends TestCase {

  private long brute(final int[][] board, final int alphabet, final Condition condition, final int cell, final boolean down) {
    final int rows = board.length;
    final int cols = board[0].length;
    if (cell == rows * cols) {
      if (condition == Condition.BALANCED) {
        final int[] freq = new int[alphabet];
        for (final int[] row : board) {
          for (final int v : row) {
            ++freq[v];
          }
        }
        Arrays.sort(freq);
        return freq[alphabet - 1] - freq[0] <= 1 ? 1 : 0;
      }
      return condition != Condition.DECREASING_DIAGONAL || down ? 1 : 0;
    }
    final int r = cell / cols;
    final int c = cell % cols;
    int west = 0;
    for (int j = 0; j < c; ++j) {
      west += board[r][j];
    }
    int north = 0;
    for (int i = 0; i < r; ++i) {
      north += board[i][c];
    }
    int diag = 0;
    final int length = Math.min(r, c);
    for (int i = 1; i <= length; ++i) {
      diag += board[r - i][c - i];
    }
    long count = 0;
    for (int v = 0; v < alphabet; ++v) {
      final boolean decreasing = length * v < diag;
      if (r * v >= north && c * v >= west && (condition != Condition.DIAGONALS || !decreasing)) {
        board[r][c] = v;
        count += brute(board, alphabet, condition, cell + 1, down || decreasing);
      }
    }
    return count;
  }

  public void testAllConditions() {
    for (final Condition condition : Condition.values()) {
      for (int q = 2; q <= 4; ++q) {
        final RunningAverageGrid array = new RunningAverageGrid(1, 1, 1, q, condition);
        for (int h = 1; h <= 3; ++h) {
          for (int w = 1; w <= 3; ++w) {
            assertEquals(Z.valueOf(brute(new int[h][w], q, condition, 0, false)), array.matrixElement(h, w));
          }
        }
      }
    }
  }

  public void testPublishedDiagonals() {
    assertEquals(Z.valueOf(4848), new RunningAverageGrid(1, 1, 1, 3, Condition.NONE).matrixElement(4, 4));
    assertEquals(Z.valueOf(4572), new RunningAverageGrid(1, 1, 1, 3, Condition.DIAGONALS).matrixElement(4, 4));
    assertEquals(Z.valueOf(276), new RunningAverageGrid(1, 1, 1, 3, Condition.DECREASING_DIAGONAL).matrixElement(4, 4));
    assertEquals(Z.valueOf(342), new RunningAverageGrid(1, 1, 1, 3, Condition.BALANCED).matrixElement(4, 4));
    assertEquals(Z.valueOf(167171), new RunningAverageGrid(1, 1, 1, 3, Condition.NONE).matrixElement(5, 5));
    assertEquals(Z.valueOf(153796), new RunningAverageGrid(1, 1, 1, 3, Condition.DIAGONALS).matrixElement(5, 5));
    assertEquals(Z.valueOf(9005581), new RunningAverageGrid(1, 1, 1, 3, Condition.DIAGONALS).matrixElement(6, 6));
    assertEquals(Z.valueOf(28966191), new RunningAverageGrid(1, 1, 1, 6, Condition.BALANCED).matrixElement(7, 3));
  }

  public void testQuotaCompression() {
    for (int q = 3; q <= 4; ++q) {
      final RunningAverageGrid array = new RunningAverageGrid(1, 1, 1, q, Condition.BALANCED);
      final Z expected = Z.valueOf(brute(new int[4][3], q, Condition.BALANCED, 0, false));
      assertEquals(expected, array.matrixElement(4, 3));
      assertEquals(expected, array.matrixElement(3, 4));
    }
  }

  public void testPartialQuotaBounds() {
    final RunningAverageGrid array = new RunningAverageGrid(1, 1, 1, 5, Condition.BALANCED);
    final Z expected = Z.valueOf(brute(new int[3][3], 5, Condition.BALANCED, 0, false));
    assertEquals(expected, array.matrixElement(3, 3));
  }
}
