package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import junit.framework.TestCase;

/**
 * Equivalence tests for packed king-neighbor counts and rolling heights.
 * @author Gregory Morse
 */
public class PackedKingNeighborTest extends TestCase {

  public void testInterleavedHeights() {
    for (final Directions direction : Directions.values()) {
      for (final boolean equal : new boolean[] {false, true}) {
        for (final int[] rule : new int[][] {{0, 1, 3}, {2, 3}, {0, 1, 2, 3, 4, 5, 6}, {0, 2, 7}}) {
          final SparseKingNeighborTable table = new SparseKingNeighborTable(direction, equal, rule);
          for (final int width : new int[] {1, 4, 2, 3}) {
            for (final int height : new int[] {1, 4, 2, 5, 3, 6, 8, 4}) {
              final Z expected = table.countSparse(height, width, direction);
              assertEquals(expected, table.countPacked(height, width, direction));
              assertEquals(expected, table.countDense(height, width, direction));
            }
          }
        }
      }
    }
  }

  public void testWideAndLargeCounts() {
    final SparseKingNeighborTable free = new SparseKingNeighborTable(Directions.KING, true, 0, 1, 2, 3, 4, 5, 6, 7, 8);
    assertEquals(Z.ONE.shiftLeft(159), free.countPacked(80, 2, Directions.KING));
    assertEquals(Z.ONE.shiftLeft(159), free.countDense(80, 2, Directions.KING));
    final SparseKingNeighborTable forced = new SparseKingNeighborTable(Directions.KING, false, 0);
    assertEquals(Z.ONE, forced.matrixElement(14, 15));
    assertEquals(Z.ONE, forced.matrixElement(32, 33));
  }
}
