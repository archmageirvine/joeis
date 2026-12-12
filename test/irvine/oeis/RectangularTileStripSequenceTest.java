package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a219.A219927;
import junit.framework.TestCase;

public class RectangularTileStripSequenceTest extends TestCase {

  public void testSquares() {
    final Sequence profile = new RectangularTileStripSequence(8, RectangularTileStripSequence.Mode.SQUARES, 1);
    final Sequence rational = new A219927();
    for (int k = 0; k < 18; ++k) {
      assertEquals(rational.next(), profile.next());
    }
  }

  public void testEqualAreasAtWidthTwo() {
    final Sequence strip = new RectangularTileStripSequence(2, RectangularTileStripSequence.Mode.EQUAL_AREA, 0);
    assertEquals(Z.ONE, strip.next());
    assertEquals(Z.TWO, strip.next());
    assertEquals(Z.FOUR, strip.next());
    assertEquals(Z.SIX, strip.next());
  }

  public void testCompressedLengths() {
    final int width = 4;
    final Sequence compressed = new RectangularTileStripSequence(width, RectangularTileStripSequence.Mode.EQUAL_AREA, 0);
    assertEquals(Z.ONE, compressed.next());
    for (int n = 1; n <= 12; ++n) {
      Z total = Z.ZERO;
      for (int area = 1; area <= width * n; ++area) {
        if (width * n % area == 0) {
          final Sequence ordinary = new RectangularTileStripSequence(width, RectangularTileStripSequence.Mode.FIXED_AREA, area);
          total = total.add(ordinary.skip(n).next());
        }
      }
      assertEquals(total, compressed.next());
    }
  }
}
