package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the stencil transfer and the modular-kernel shortcut.
 * @author Gregory Morse
 */
public class NeighborResidueArrayTest extends TestCase {

  private static boolean accepts(final int[] sums, final int[] sizes, final int value, final int q, final NeighborResidueArray.Rule rule) {
    final int cross = sums[0] + sums[1];
    final int degree = sizes[0] + sizes[1];
    switch (rule) {
      case UNEQUAL_CROSS:
        return value != cross % q;
      case EQUAL_CROSS:
        return value == cross % q;
      case EQUAL_EITHER_AXIS:
        return value == sums[0] % q || value == sums[1] % q;
      case EQUAL_CROSS_OR_DIAGONAL:
        return value == cross % q || value == sums[2] % q;
      case UNEQUAL_DIAGONAL:
        return value != sums[2] % q;
      case UNEQUAL_KING:
        return value != (cross + sums[2]) % q;
      case UNEQUAL_AVERAGE:
        return degree == 0 || value * degree != cross;
      case UNEQUAL_CENTER_AVERAGE:
        return value + cross != degree + 1;
      case UNEQUAL_KING_CENTER_AVERAGE:
        return value + cross + sums[2] != degree + sizes[2] + 1;
      case UNEQUAL_NW_AVERAGE:
        return sizes[3] == 0 || value * sizes[3] != sums[3];
      default:
        return sizes[3] + sizes[4] == 0 || value * (sizes[3] + sizes[4]) != sums[3] + sums[4];
    }
  }

  private static boolean valid(final int[][] board, final int q, final NeighborResidueArray.Rule rule) {
    final int[] sums = new int[5];
    final int[] sizes = new int[5];
    for (int r = 0; r < board.length; ++r) {
      for (int c = 0; c < board[0].length; ++c) {
        Arrays.fill(sums, 0);
        Arrays.fill(sizes, 0);
        for (int i = Math.max(0, r - 1); i <= Math.min(r + 1, board.length - 1); ++i) {
          for (int j = Math.max(0, c - 1); j <= Math.min(c + 1, board[0].length - 1); ++j) {
            if (i != r || j != c) {
              final int kind = i == r ? 0 : j == c ? 1 : 2;
              sums[kind] += board[i][j];
              ++sizes[kind];
              if (i <= r && j <= c) {
                final int nw = kind == 2 ? 4 : 3;
                sums[nw] += board[i][j];
                ++sizes[nw];
              }
            }
          }
        }
        if (!accepts(sums, sizes, board[r][c], q, rule)) {
          return false;
        }
      }
    }
    return true;
  }

  private static long brute(final int[][] board, final int k, final int alphabet, final int q, final NeighborResidueArray.Rule rule) {
    if (k == board.length * board[0].length) {
      return valid(board, q, rule) ? 1 : 0;
    }
    long count = 0;
    for (int v = 0; v < alphabet; ++v) {
      board[k / board[0].length][k % board[0].length] = v;
      count += brute(board, k + 1, alphabet, q, rule);
    }
    return count;
  }

  public void testTransfersAgainstEnumeration() {
    for (final NeighborResidueArray.Rule rule : NeighborResidueArray.Rule.values()) {
      for (int q = 2; q <= 4; ++q) {
        final NeighborResidueArray seq = new NeighborResidueArray(q, q, rule, 1);
        for (int h = 1; h <= 3; ++h) {
          for (int w = 1; w <= (q == 4 ? 2 : 3); ++w) {
            final Z expected = Z.valueOf(brute(new int[h][w], 0, q, q, rule));
            final String key = rule + " mod " + q + " " + h + "x" + w;
            assertEquals(key, expected, seq.transfer(w, h));
            assertEquals(key, expected, seq.matrixElement(h, w));
          }
        }
      }
    }
  }

  public void testDifferentAlphabetAndModulus() {
    for (final NeighborResidueArray.Rule rule : NeighborResidueArray.Rule.values()) {
      final NeighborResidueArray seq = new NeighborResidueArray(2, 3, rule, 1);
      assertEquals(rule.toString(), Z.valueOf(brute(new int[3][4], 0, 2, 3, rule)), seq.matrixElement(3, 4));
    }
  }

  public void testCompositeKernel() {
    final GridResidueKernel zero = new GridResidueKernel(4, 2, true);
    assertEquals(Z.FOUR, zero.count(1));
    assertEquals(Z.EIGHT, zero.count(3));
    final NeighborResidueArray seq = new NeighborResidueArray(4, 4, NeighborResidueArray.Rule.UNEQUAL_CROSS, 1);
    for (int h = 3; h <= 5; ++h) {
      assertEquals(seq.transfer(4, h), seq.matrixElement(h, 4));
    }
  }
}
