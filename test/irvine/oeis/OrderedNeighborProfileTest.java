package irvine.oeis;

import irvine.oeis.OrderedNeighborArray.Rule;
import junit.framework.TestCase;

/**
 * Compare the packed and arbitrary-precision profile representations.
 * @author Gregory Morse
 */
public class OrderedNeighborProfileTest extends TestCase {

  public void testRepresentations() {
    for (final Rule rule : Rule.values()) {
      for (int q = 1; q <= 7; ++q) {
        final OrderedNeighborArray packed = new OrderedNeighborArray(q, rule);
        final OrderedNeighborArray wide = new OrderedNeighborArray(q, rule, false);
        for (int r = 1; r <= 6; ++r) {
          for (int c = 1; c <= 4; ++c) {
            assertEquals(wide.matrixElement(r, c), packed.matrixElement(r, c));
          }
        }
      }
    }
  }
}
