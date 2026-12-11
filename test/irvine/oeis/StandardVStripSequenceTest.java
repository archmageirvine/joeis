package irvine.oeis;

import irvine.math.z.Z;

public class StandardVStripSequenceTest extends RectangularTileStripSequenceTest {

  public void testWidthTwo() {
    final Sequence strip = new RectangularTileStripSequence(2, RectangularTileStripSequence.Mode.STANDARD_V, 0);
    Z previous = Z.ONE;
    Z expected = Z.ONE;
    for (int n = 0; n < 21; ++n) {
      // The starting columns of length-two V pieces form an
      // independent set on the n-1 possible starting positions.
      assertEquals(expected, strip.next());
      final Z next = n == 0 ? Z.ONE : expected.add(previous);
      previous = expected;
      expected = next;
    }
  }
}
