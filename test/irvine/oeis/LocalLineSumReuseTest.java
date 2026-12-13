package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests whole-window line masks against exhaustive enumeration.
 * @author Gregory Morse
 */
public class LocalLineSumReuseTest extends TestCase {

  private static boolean allowed(final int mask, final int sum) {
    return (mask & 1 << sum) != 0;
  }

  private static boolean valid(final int[][] board, final int mask) {
    for (int i = 0; i + 2 < board.length; ++i) {
      for (int j = 0; j + 2 < board[0].length; ++j) {
        for (int t = 0; t < 3; ++t) {
          if (!allowed(mask, board[i + t][j] + board[i + t][j + 1] + board[i + t][j + 2])
            || !allowed(mask, board[i][j + t] + board[i + 1][j + t] + board[i + 2][j + t])) {
            return false;
          }
        }
        if (!allowed(mask, board[i][j] + board[i + 1][j + 1] + board[i + 2][j + 2])
          || !allowed(mask, board[i][j + 2] + board[i + 1][j + 1] + board[i + 2][j])) {
          return false;
        }
      }
    }
    return true;
  }

  private static long brute(final int[][] board, final int q, final int mask, final int pos) {
    final int width = board[0].length;
    if (pos == board.length * width) {
      return valid(board, mask) ? 1 : 0;
    }
    long count = 0;
    for (int b = 0; b < q; ++b) {
      board[pos / width][pos % width] = b;
      count += brute(board, q, mask, pos + 1);
    }
    return count;
  }

  public void testAllSmallBinaryMasks() {
    for (int mask = 0; mask < 16; ++mask) {
      final LocalLineSumArray seq = new LocalLineSumArray(1, 3, 3, 2, mask, mask, mask, mask);
      assertEquals(Z.valueOf(brute(new int[3][3], 2, mask, 0)), seq.matrixElement(3, 3));
      final Z expected = Z.valueOf(brute(new int[4][3], 2, mask, 0));
      assertEquals(expected, seq.matrixElement(4, 3));
      assertEquals(expected, seq.matrixElement(3, 4));
    }
  }

  public void testTernaryAndQuaternary() {
    final int mask = 0x6b;
    final LocalLineSumArray ternary = new LocalLineSumArray(1, 3, 3, 3, mask, mask, mask, mask);
    assertEquals(Z.valueOf(293), ternary.matrixElement(3, 3));
    final LocalLineSumArray quaternary = new LocalLineSumArray(1, 3, 3, 4, 0x333, 0x333, 0x333, 0x333);
    assertEquals(Z.valueOf(1280), quaternary.matrixElement(3, 3));
  }
}
