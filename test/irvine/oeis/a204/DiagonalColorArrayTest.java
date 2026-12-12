package irvine.oeis.a204;

import irvine.math.z.Z;
import irvine.oeis.DiagonalColorArray;
import junit.framework.TestCase;

/**
 * Compare against the original determinant rule on small rectangles.
 * @author Gregory Morse
 */
public class DiagonalColorArrayTest extends TestCase {

  private long count(final int[][] board, final int k) {
    final int w = board[0].length;
    if (k == board.length * w) {
      return 1;
    }
    final int i = k / w;
    final int j = k % w;
    long total = 0;
    for (int y = 0; y < 3; ++y) {
      board[i][j] = y;
      if (i == 0 || j == 0 || determinant(board, i, j) != 0) {
        total += count(board, k + 1);
      }
    }
    return total;
  }

  private int determinant(final int[][] a, final int i, final int j) {
    return (a[i][j] + a[i][j - 1]) * (a[i - 1][j] + a[i - 1][j - 1])
      - (a[i][j] + a[i - 1][j]) * (a[i][j - 1] + a[i - 1][j - 1]);
  }

  public void testSmallBoards() {
    final DiagonalColorArray color = new DiagonalColorArray();
    for (int h = 1; h <= 3; ++h) {
      for (int w = 1; w <= 3; ++w) {
        assertEquals(Z.valueOf(count(new int[h][w], 0)), color.get(h, w));
      }
    }
  }
}
