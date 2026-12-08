package irvine.oeis;

import irvine.oeis.a274.A274640;
import junit.framework.TestCase;

/**
 * Check the color projection against the unbounded queen spiral.
 * @author Gregory Morse
 */
public class QueenPositionProjectionTest extends TestCase {

  public void testColorPositions() {
    final Sequence full = new A274640();
    final Sequence[] projections = new Sequence[11];
    for (int color = 1; color < projections.length; ++color) {
      projections[color] = new GreedySquareSpiral.ColorPosition(1, color);
    }
    for (long position = 0; position < 10000; ++position) {
      final int color = full.next().intValueExact();
      if (color < projections.length) {
        assertEquals(position, projections[color].next().longValueExact());
      }
    }
  }
}
