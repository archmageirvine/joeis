package irvine.oeis;

import irvine.oeis.KingNeighborArray.Directions;
import junit.framework.TestCase;

/**
 * Tests for the sorted rectangle ordering and transposition.
 * @author Gregory Morse
 */
public class SortedLocalMinimumImageTableTest extends TestCase {

  public void testAntidiagonals() {
    for (final Directions dirs : Directions.values()) {
      final Sequence table = new SortedLocalMinimumImageTable(3, dirs, true, false, false);
      for (int diagonal = 2; diagonal <= 7; ++diagonal) {
        for (int rows = 1; rows < diagonal; ++rows) {
          final Sequence strip = new SortedLocalMinimumImageSequence(diagonal - rows, 3, dirs, true, false, false);
          assertEquals(strip.skip(rows - 1L).next(), table.next());
        }
      }
    }
  }

  public void testRectangle() {
    for (final Directions dirs : Directions.values()) {
      for (int n = 1; n <= 4; ++n) {
        final Sequence seq = new SortedLocalMinimumImageSequence(3, 3, dirs, false, true, true);
        assertEquals(seq.skip(n - 1L).next(), SortedLocalMinimumImageTable.count(n, 3, 3, dirs, false, true, true));
      }
    }
  }
}
