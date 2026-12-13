package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import junit.framework.TestCase;

/**
 * Checks the color identifications between the two diagonal parity classes.
 * @author Gregory Morse
 */
public class DiagonalParityTest extends TestCase {

  public void testSplit() {
    for (int colors = 1; colors <= 4; ++colors) {
      final ColorOrbitNeighborArray table = new ColorOrbitNeighborArray(colors, Directions.BOTH_DIAGONALS, true, 0);
      for (int n = 1; n <= 5; ++n) {
        for (int k = 1; k <= n; ++k) {
          assertEquals(table.countRectangle(n, k), table.countDiagonalRectangle(n, k));
        }
      }
    }
    final ColorOrbitNeighborArray table = new ColorOrbitNeighborArray(3, Directions.BOTH_DIAGONALS, true, 0);
    assertEquals(new Z("277024322215296"), table.matrixElement(6, 6));
  }
}
