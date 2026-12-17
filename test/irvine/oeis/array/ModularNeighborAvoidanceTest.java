package irvine.oeis.array;

import irvine.oeis.array.ModularNeighborAvoidance.Board;
import junit.framework.TestCase;

/**
 * Check the three neighborhoods directly on a two-row board.
 * @author Gregory Morse
 */
public class ModularNeighborAvoidanceTest extends TestCase {

  public void testBoards() {
    for (final Board board : Board.values()) {
      final ModularNeighborAvoidance seq = new ModularNeighborAvoidance(board);
      for (int q = 2; q <= 9; ++q) {
        int count = 0;
        for (int x = 0; x < q; ++x) {
          for (int y = 0; y < q; ++y) {
            for (int z = 0; z < q; ++z) {
              final int s = board == Board.SYMMETRIC ? 2 * y : y;
              if (x != (s + (board == Board.TRIANGULAR ? z : 0)) % q && y != (x + z) % q
                && z != (s + (board == Board.TRIANGULAR ? x : 0)) % q) {
                ++count;
              }
            }
          }
        }
        assertEquals(count, seq.matrixElement(2, q - 1).intValueExact());
      }
    }
  }
}
