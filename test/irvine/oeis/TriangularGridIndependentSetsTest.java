package irvine.oeis;

import irvine.oeis.TriangularSubtriangleLimit.Symmetry;
import junit.framework.TestCase;

/**
 * Tests for the triangular-grid distance exclusion.
 * @author Gregory Morse
 */
public class TriangularGridIndependentSetsTest extends TestCase {

  public void testDistanceExclusion() {
    for (int d = 2; d <= 5; ++d) {
      final Sequence actual = new TriangularGridIndependentSets(d);
      final Sequence upright = new TriangularSubtriangleLimit(d, 1, true, Symmetry.NONE);
      final Sequence both = new TriangularSubtriangleLimit(d, 1, false, Symmetry.NONE);
      for (int n = 0; n <= 9; ++n) {
        final var value = actual.next();
        assertEquals(value, upright.next());
        assertEquals(value, both.next());
      }
    }
  }
}
