package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import junit.framework.TestCase;

/**
 * Tests the score-row transfer against direct enumeration on binary rectangles.
 * @author Gregory Morse
 */
public class LexicographicBlockScoreArrayTest extends TestCase {

  private static boolean accepted(final int bits, final int n, final int k, final boolean rowUp, final boolean colUp) {
    final int[][] scores = new int[n - 1][k - 1];
    for (int i = 0; i + 1 < n; ++i) {
      for (int j = 0; j + 1 < k; ++j) {
        final int p = i * k + j;
        scores[i][j] = (bits >>> p & 1) + (bits >>> (p + 1) & 1)
          + (bits >>> (p + k) & 1) + (bits >>> (p + k + 1) & 1);
      }
    }
    for (int i = 1; i + 1 < n; ++i) {
      for (int j = 0; j + 1 < k; ++j) {
        if (scores[i - 1][j] != scores[i][j]) {
          if ((scores[i - 1][j] < scores[i][j]) != rowUp) {
            return false;
          }
          break;
        }
      }
    }
    for (int j = 1; j + 1 < k; ++j) {
      for (int i = 0; i + 1 < n; ++i) {
        if (scores[i][j - 1] != scores[i][j]) {
          if ((scores[i][j - 1] < scores[i][j]) != colUp) {
            return false;
          }
          break;
        }
      }
    }
    return true;
  }

  private void check(final int n, final int k, final boolean rowUp, final boolean colUp) {
    int count = 0;
    for (int bits = 0; bits < (1 << (n * k)); ++bits) {
      if (accepted(bits, n, k, rowUp, colUp)) {
        ++count;
      }
    }
    final LexicographicBlockScoreArray array = new LexicographicBlockScoreArray(1, 2, 2, 2, Score.SUM, rowUp, colUp);
    assertEquals(Z.valueOf(count), array.matrixElement(n, k));
  }

  public void testBothAscending() {
    check(2, 4, true, true);
    check(3, 4, true, true);
  }

  public void testMixedOrders() {
    check(3, 4, true, false);
    check(4, 3, true, false);
    check(3, 4, false, true);
  }

  public void testNoBlock() {
    final LexicographicBlockScoreArray array = new LexicographicBlockScoreArray(1, 2, 2, 3, Score.DETERMINANT, false, true);
    assertEquals(Z.valueOf(3).pow(9), array.matrixElement(1, 9));
  }
}
