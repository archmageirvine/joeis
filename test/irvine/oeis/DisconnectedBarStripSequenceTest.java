package irvine.oeis;

import irvine.math.z.Z;

public class DisconnectedBarStripSequenceTest extends StraightBarStripSequenceTest {

  public void testPairedCells() {
    final Sequence strip = new DisconnectedBarStripSequence(1, "o_o");
    for (int n = 0; n <= 24; ++n) {
      // The even and odd cell chains must each have an even number of cells.
      assertEquals(n % 4 == 0 ? Z.ONE : Z.ZERO, strip.next());
    }
  }

  public void testThinBoardWithoutHorizontalPieces() {
    final Sequence strip = new DisconnectedBarStripSequence(16, "oooo____oooo");
    for (int n = 0; n < 12; ++n) {
      assertEquals(Z.ONE, strip.next());
    }
  }
}
