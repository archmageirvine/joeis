package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.OrderedNeighborArray.Rule;
import junit.framework.TestCase;

/**
 * Check high-palette strips against explicit single-column words.
 * @author Gregory Morse
 */
public class OrderedNeighborStripTest extends TestCase {

  private long scan(final int size, final int q) {
    long limit = 1;
    for (int i = 0; i < size; ++i) {
      limit *= q;
    }
    long count = 0;
    for (long word = 0; word < limit; ++word) {
      int prev = 0;
      long tail = word;
      boolean ok = true;
      for (int i = 0; i < size; ++i) {
        final int cell = (int) (tail % q);
        tail /= q;
        if (cell > prev && cell > tail % q) {
          ok = false;
          break;
        }
        prev = cell;
      }
      if (ok) {
        ++count;
      }
    }
    return count;
  }

  public void testSingleColumn() {
    for (int q = 2; q <= 8; ++q) {
      final OrderedNeighborArray orth = new OrderedNeighborArray(q - 1, Rule.ORTHOGONAL);
      final OrderedNeighborArray two = new OrderedNeighborArray(q - 1, Rule.TWO_ORTHOGONAL);
      final OrderedNeighborArray directed = new OrderedNeighborArray(q - 1, Rule.NW_E_S);
      for (int size = 1; size <= 5; ++size) {
        assertEquals(Z.valueOf(scan(size, q)), orth.matrixElement(size, 1));
      }
      // A positive chain in just one column cannot satisfy either rule at its end.
      assertEquals(Z.ONE, two.matrixElement(12, 1));
      assertEquals(Z.ONE, directed.matrixElement(12, 1));
    }
  }
}
