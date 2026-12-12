package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a219.A219867;
import junit.framework.TestCase;

public class StripTilingSequenceTest extends TestCase {

  public void testWidthThreeGeneratingFunction() {
    final Sequence profile = new StripTilingSequence(3, StripTilingSequence.Tiles.DOMINO_STRAIGHT);
    final Sequence rational = new A219867();
    for (int k = 0; k < 40; ++k) {
      assertEquals(rational.next(), profile.next());
    }
  }

  public void testMonominoesAndRightTrominoes() {
    final Sequence strip = new StripTilingSequence(2, StripTilingSequence.Tiles.MONOMINO_RIGHT);
    assertEquals(Z.ONE, strip.next());
    assertEquals(Z.ONE, strip.next());
    // At length two: either four monominoes or one of four right trominoes.
    assertEquals(Z.FIVE, strip.next());
  }
}
