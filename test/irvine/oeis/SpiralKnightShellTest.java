package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.SpiralKnightGame.Output;
import irvine.oeis.SpiralKnightGame.Rule;
import junit.framework.TestCase;

/**
 * Check shell counts against the full board in spiral order.
 * @author Gregory Morse
 */
public class SpiralKnightShellTest extends TestCase {

  public void testShells() {
    final Sequence full = new SpiralKnightGame(0, 2, Rule.STANDARD, Output.TURN, 0);
    final Sequence black = new SpiralKnightGame(0, 2, Rule.STANDARD, Output.SHELL, 0);
    final Sequence red = new SpiralKnightGame(0, 2, Rule.STANDARD, Output.SHELL, 1);
    for (int n = 0; n <= 50; ++n) {
      final int[] counts = new int[2];
      for (int k = 0; k < Math.max(1, 8 * n); ++k) {
        final int turn = full.next().intValueExact();
        if (turn != 0) {
          ++counts[(turn - 1) & 1];
        }
      }
      assertEquals(Z.valueOf(counts[0]), black.next());
      assertEquals(Z.valueOf(counts[1]), red.next());
    }
  }
}
