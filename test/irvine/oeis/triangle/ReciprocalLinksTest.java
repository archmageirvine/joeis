package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.triangle.ReciprocalLinks.Rule;
import junit.framework.TestCase;

/**
 * Tests for the corresponding class.
 * @author Gregory Morse
 */
public class ReciprocalLinksTest extends TestCase {

  public void testCompleteGraph() {
    // K4: empty, four triangles and three undirected Hamilton cycles.
    assertEquals(Z.EIGHT, new ReciprocalLinks(ReciprocalLinks.KING, Rule.CYCLES).matrixElement(2, 2));
    assertEquals(Z.FOUR, new ReciprocalLinks(ReciprocalLinks.KING, Rule.NO_TRIANGLES).matrixElement(2, 2));
    assertEquals(Z.TEN, new ReciprocalLinks(ReciprocalLinks.KING, Rule.MATCHING).matrixElement(2, 2));
  }

  public void testTurns() {
    final int axes = ReciprocalLinks.HORIZONTAL | ReciprocalLinks.VERTICAL;
    assertEquals(Z.FOUR, new ReciprocalLinks(axes, Rule.CYCLES).matrixElement(2, 3));
    assertEquals(Z.THREE, new ReciprocalLinks(axes, Rule.TURNS).matrixElement(2, 3));
  }
}
