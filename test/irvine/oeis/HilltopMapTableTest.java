package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import junit.framework.TestCase;

/**
 * Tests packed and wide hilltop profiles and antidiagonal orientation.
 * @author Gregory Morse
 */
public class HilltopMapTableTest extends TestCase {

  public void testDiagonal() {
    for (int n = 1; n <= 6; ++n) {
      for (int r = 1; r <= 4; ++r) {
        assertEquals(HilltopMapTable.countWide(n, n, r, Directions.HORIZONTAL_ANTIDIAGONAL),
          HilltopMapTable.countDiagonal(n, r));
      }
    }
  }

  public void testWide() {
    for (final Directions dirs : Directions.values()) {
      for (int width = 1; width <= 3; ++width) {
        for (int radius = 1; radius <= 4; ++radius) {
          final Sequence seq = new HilltopMapSequence(width, radius, dirs);
          for (int height = 1; height <= 2 * radius + 1; ++height) {
            assertEquals(seq.next(), HilltopMapTable.countWide(height, width, radius, dirs));
          }
        }
      }
    }
    // At radius 20 a connected 2 by 4 array has every nonempty
    // set as a hilltop map, and its intermediate masks cross a machine word.
    assertEquals(Z.valueOf(255), HilltopMapTable.countWide(2, 4, 20, Directions.HORIZONTAL_ANTIDIAGONAL));
  }

  public void testOrientation() {
    final Directions dirs = Directions.HORIZONTAL_ANTIDIAGONAL;
    final Sequence table = new HilltopMapTable(2, dirs);
    for (int sum = 2; sum <= 9; ++sum) {
      for (int rows = 1; rows < sum; ++rows) {
        assertEquals(HilltopMapTable.countWide(rows, sum - rows, 2, dirs), table.next());
      }
    }
  }
}
