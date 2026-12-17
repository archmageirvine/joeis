package irvine.oeis.array;

import irvine.math.z.Z;
import irvine.oeis.array.NeighborColorArrays.Moves;
import irvine.oeis.array.NeighborColorArrays.Rule;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class NeighborColorArraysTest extends TestCase {

  public void testDirections() {
    final NeighborColorArrays s = new NeighborColorArrays(3, Moves.SLANTED, Rule.COMPLEMENT, false);
    assertEquals(Z.THREE, s.matrixElement(1, 2));
    assertEquals(Z.ZERO, s.matrixElement(2, 1));
    assertEquals(Z.valueOf(114), new NeighborColorArrays(3, Moves.HORIZONTAL_DIAGONALS, Rule.SUCCESSOR, false).matrixElement(3, 3));
  }

  public void testBoth() {
    final NeighborColorArrays s = new NeighborColorArrays(4, Moves.ORTHOGONAL, Rule.BOTH, false);
    assertEquals(Z.valueOf(40), s.matrixElement(3, 4));
    assertEquals(Z.valueOf(16), s.matrixElement(4, 2));
    assertEquals(Z.valueOf(22), new NeighborColorArrays(4, Moves.ORTHOGONAL, Rule.BOTH, true).matrixElement(2, 5));
  }
}
