package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import junit.framework.TestCase;

/**
 * Verify the sparse king-neighbor frontier and its arbitrary-width encoding.
 * @author Gregory Morse
 */
public class SparseKingNeighborTableTest extends TestCase {

  public void testSmallRectangles() {
    for (final Directions direction : Directions.values()) {
      for (final boolean equal : new boolean[] {false, true}) {
        for (final int[] rule : new int[][] {{2, 3}, {0, 1, 3}, {1, 3, 5, 7}}) {
          final SparseKingNeighborTable table = new SparseKingNeighborTable(direction, equal, rule);
          for (int n = 1; n <= 4; ++n) {
            for (int k = 1; k <= 4; ++k) {
              assertEquals(table.count(n, k, direction), table.countSparse(n, k, direction));
            }
          }
        }
      }
    }
  }

  public void testWideFrontier() {
    // All kings must have no unlike neighbor; connectedness forces the all-zero board.
    final SparseKingNeighborTable table = new SparseKingNeighborTable(Directions.KING, false, 0);
    assertEquals(Z.ONE, table.matrixElement(12, 12));
    assertEquals(Z.ONE, table.matrixElement(32, 32));
  }
}
