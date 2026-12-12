package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the row transfer against literal board enumeration.
 * @author Gregory Morse
 */
public class PairSumArrayTest extends TestCase {

  private boolean ordered(final int[][] board, final boolean lexicographic) {
    for (int r = 1; r < board.length; ++r) {
      for (int c = 1; c < board[0].length; ++c) {
        final int upper = board[r - 1][c - 1] + board[r - 1][c];
        final int lower = board[r][c - 1] + board[r][c];
        if (lower < upper) {
          return false;
        }
        if (lexicographic && lower > upper) {
          break;
        }
      }
    }
    return true;
  }

  private int boards(final int[][] board, final int q, final int k, final boolean lexicographic) {
    final int height = board.length;
    final int width = board[0].length;
    if (k == height * width) {
      final int[][] transpose = new int[width][height];
      for (int i = 0; i < height; ++i) {
        for (int j = 0; j < width; ++j) {
          transpose[j][i] = board[i][j];
        }
      }
      return ordered(board, lexicographic) && ordered(transpose, lexicographic) ? 1 : 0;
    }
    int total = 0;
    for (int v = 0; v < q; ++v) {
      board[k / width][k % width] = v;
      total += boards(board, q, k + 1, lexicographic);
    }
    return total;
  }

  public void testSmallRectangles() {
    for (final boolean lexicographic : new boolean[] {false, true}) {
      for (int q = 2; q <= 3; ++q) {
        final PairSumArray counts = new PairSumArray(q - 1, lexicographic);
        for (int h = 2; h <= 4; ++h) {
          for (int w = 1; w <= 3; ++w) {
            final Z expected = Z.valueOf(boards(new int[h][w], q, 0, lexicographic));
            assertEquals(expected, counts.get(h, w));
            assertEquals(expected, counts.get(w, h));
          }
        }
      }
    }
  }
}
