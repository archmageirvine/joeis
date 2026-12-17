package irvine.oeis.partition;

import irvine.math.z.Z;
import irvine.oeis.a000.A000085;
import junit.framework.TestCase;

/**
 * Test solid tableaux against ordinary tableaux and exhaustive small growth.
 * @author Gregory Morse
 */
public class SolidTableauxTest extends TestCase {

  private void grow(final int[][] board, final int n, final int[][] counts) {
    ++counts[n][board[0][0]];
    if (n < counts.length - 1) {
      for (int i = 0; i <= n; ++i) {
        for (int j = 0; j <= n; ++j) {
          if ((i == 0 || board[i - 1][j] > board[i][j]) && (j == 0 || board[i][j - 1] > board[i][j])) {
            ++board[i][j];
            grow(board, n + 1, counts);
            --board[i][j];
          }
        }
      }
    }
  }

  public void testAllAxes() {
    final int[][] counts = new int[10][10];
    grow(new int[10][10], 0, counts);
    final SolidTableaux t = new SolidTableaux(0, -1, SolidTableaux.Mode.EXACT);
    final A000085 flat = new A000085();
    for (int n = 0; n < counts.length; ++n) {
      for (int k = 0; k <= n; ++k) {
        final Z value = t.next();
        assertEquals(counts[n][k], value.intValueExact());
        if (k == Math.min(n, 1)) {
          assertEquals(flat.next(), value);
        }
      }
    }
  }
}
