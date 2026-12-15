package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.SpiralKnightGame.Output;
import irvine.oeis.SpiralKnightGame.Rule;
import junit.framework.TestCase;

/**
 * Test knight placements against a direct scan of all previous moves.
 * @author Gregory Morse
 */
public class SpiralKnightGameTest extends TestCase {

  private boolean legal(final int[] x, final int[] y, final int[] moves, final int turn, final int cell, final int players, final Rule rule) {
    for (int j = 0; j < turn; ++j) {
      final int k = moves[j];
      final boolean enemy = rule == Rule.CYCLIC ? (turn - j) % players == 1 : (turn - j) % players != 0;
      if (cell == k || (enemy && Math.abs((x[cell] - x[k]) * (y[cell] - y[k])) == 2)) {
        return false;
      }
    }
    return true;
  }

  public void testGames() {
    final int[] x = new int[2048];
    final int[] y = new int[x.length];
    int dx = 1;
    int dy = 0;
    int end = 0;
    for (int length = 1; length <= 40; ++length) {
      for (int side = 0; side < 2; ++side) {
        for (int j = 0; j < length; ++j) {
          x[end + 1] = x[end] + dx;
          y[end + 1] = y[end] + dy;
          ++end;
        }
        final int t = dx;
        dx = -dy;
        dy = t;
      }
    }
    for (final Rule rule : Rule.values()) {
      final int players = rule == Rule.FORWARD ? 2 : 3;
      final SpiralKnightGame[] games = new SpiralKnightGame[players];
      for (int k = 0; k < players; ++k) {
        games[k] = new SpiralKnightGame(1, players, rule, Output.POSITION, k);
      }
      final int[] moves = new int[150];
      for (int j = 0; j < moves.length; ++j) {
        int cell = rule == Rule.FORWARD && j > 0 ? moves[j - 1] + 1 : 0;
        while (!legal(x, y, moves, j, cell, players, rule)) {
          ++cell;
        }
        moves[j] = cell;
        assertEquals(Z.valueOf(cell), games[j % players].next());
      }
    }
  }
}
