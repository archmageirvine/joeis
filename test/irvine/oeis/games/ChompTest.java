package irvine.oeis.games;

import java.util.BitSet;

import junit.framework.TestCase;

/**
 * Test the partition ranks against direct play.
 * @author Gregory Morse
 */
public class ChompTest extends TestCase {

  private int grundy(final int[] board) {
    final BitSet moves = new BitSet();
    for (int i = 0; i < board.length; ++i) {
      for (int j = i == 0 ? 1 : 0; j < board[i]; ++j) {
        final int[] child = board.clone();
        for (int k = i; k < board.length; ++k) {
          child[k] = Math.min(child[k], j);
        }
        moves.set(grundy(child));
      }
    }
    return moves.nextClearBit(0);
  }

  private void count(final int[] board, final int i, final int left, final int[] row) {
    if (left == 0) {
      ++row[grundy(board)];
    } else {
      for (int r = 1; r <= left && (i == 0 || r <= board[i - 1]); ++r) {
        board[i] = r;
        count(board, i + 1, left - r, row);
      }
      board[i] = 0;
    }
  }

  public void testTriangle() {
    final Chomp seq = new Chomp(Chomp.Statistic.TRIANGLE, 0);
    for (int n = 1; n <= 8; ++n) {
      final int[] row = new int[n];
      count(new int[n], 0, n, row);
      for (final int value : row) {
        assertEquals(value, seq.next().intValueExact());
      }
    }
  }
}
