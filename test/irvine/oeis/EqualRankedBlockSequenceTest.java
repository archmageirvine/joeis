package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for the ranked-block strip transfer.
 * @author Gregory Morse
 */
public class EqualRankedBlockSequenceTest extends TestCase {

  private static int score(final int[] board, final int top, final int width, final int[] coefficients) {
    final int[] block = {board[top], board[top + 1], board[top + width], board[top + width + 1]};
    Arrays.sort(block);
    int total = 0;
    for (int k = 0; k < block.length; ++k) {
      total += coefficients[k] * block[k];
    }
    return total;
  }

  private static int brute(final int[] board, final int cell, final int width,
                          final int alphabet, final int[] coefficients, final int step) {
    if (cell < board.length) {
      int total = 0;
      for (int digit = 0; digit < alphabet; ++digit) {
        board[cell] = digit;
        total += brute(board, cell + 1, width, alphabet, coefficients, step);
      }
      return total;
    }
    for (int r = 0; r < board.length - width; r += width) {
      for (int c = 0; c + 1 < width; ++c) {
        final int v = score(board, r + c, width, coefficients);
        if ((r > 0 && Math.abs(v - score(board, r + c - width, width, coefficients)) != step)
            || (c > 0 && Math.abs(v - score(board, r + c - 1, width, coefficients)) != step)) {
          return 0;
        }
      }
    }
    return 1;
  }

  public void testSmallStrips() {
    final int[][] statistics = {{0, 0, 0, 0}, {-1, 0, 0, 1}, {-1, 1, 1, 1}, {0, 0, 1, -1}, {1, 1, 1, 1}};
    for (int q = 2; q <= 3; ++q) {
      for (int w = 2; w <= 3; ++w) {
        for (final int[] s : statistics) {
          final Sequence seq = new EqualRankedBlockSequence(w, q, s[0], s[1], s[2], s[3]);
          final Sequence adjacent = new AdjacentRankedBlockSequence(w, q, s[0], s[1], s[2], s[3]);
          for (int h = 2; h <= 3; ++h) {
            assertEquals(Z.valueOf(brute(new int[w * h], 0, w, q, s, 0)), seq.next());
            assertEquals(Z.valueOf(brute(new int[w * h], 0, w, q, s, 1)), adjacent.next());
          }
        }
      }
    }
  }
}
