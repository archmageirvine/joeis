package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.lattice.PolyominoCode;
import irvine.math.z.Z;

public class PentominoStripSequenceTest extends StripTilingSequenceTest {

  public void testDistinctOrientations() {
    final Set<Z> orientations = new HashSet<>();
    for (final char name : "FILNPTUVWXYZ".toCharArray()) {
      for (final Z code : PolyominoCode.orientations(PentominoStripSequence.pentomino(name))) {
        assertTrue("duplicate pentomino orientation for " + name, orientations.add(code));
      }
    }
    assertEquals(63, orientations.size());
  }

  public void testStraightPentominoes() {
    final Sequence strip = new PentominoStripSequence(1, "I", 0);
    for (int n = 0; n <= 20; ++n) {
      assertEquals(n % 5 == 0 ? Z.ONE : Z.ZERO, strip.next());
    }
  }

  public void testExactlyOneX() {
    final Sequence strip = new PentominoStripSequence(3, "", 1, 'X');
    for (int n = 0; n <= 8; ++n) {
      // Each 3-by-3 window has one center, and all other cells are singletons.
      assertEquals(Z.valueOf(Math.max(0, n - 2)), strip.next());
    }
  }
}
