package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.triangle.TriangularGridPermutations.Rule;
import junit.framework.TestCase;

/**
 * Tests for the corresponding class.
 * @author Gregory Morse
 */
public class TriangularGridPermutationsTest extends TestCase {

  public void testThreeCells() {
    // All six permutations are possible: identity, three swaps and two rotations.
    final TriangularGridPermutations fixed = new TriangularGridPermutations(Rule.FIXED_POINTS);
    assertEquals(Z.TWO, fixed.matrixElement(2, 1));
    assertEquals(Z.FIVE, fixed.matrixElement(2, 2));
    assertEquals(Z.SIX, fixed.matrixElement(2, 4));
    assertEquals(Z.THREE, new TriangularGridPermutations(Rule.NO_TRANSPOSITIONS).matrixElement(2, 4));
    assertEquals(Z.THREE, new TriangularGridPermutations(Rule.TRANSPOSITIONS).matrixElement(2, 1));
  }
}
