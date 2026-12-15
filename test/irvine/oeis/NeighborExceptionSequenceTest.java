package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import junit.framework.TestCase;

/**
 * Check exact exceptions against direct enumeration.
 * @author Gregory Morse
 */
public class NeighborExceptionSequenceTest extends TestCase {

  private int direct(final int height, final Directions dirs, final boolean equal, final boolean ones, final int exceptions) {
    final int size = 3 * height;
    int total = 0;
    for (int board = 0; board < 1 << size; board += ones ? 1 : 2) {
      int bad = 0;
      for (int i = 0; i < size; ++i) {
        if (!ones || ((board >>> i) & 1) != 0) {
          int count = 0;
          for (int j = 0; j < size; ++j) {
            final int dx = i % 3 - j % 3;
            final int dy = i / 3 - j / 3;
            if (Math.max(Math.abs(dx), Math.abs(dy)) == 1 && dirs.includes(dy, dx)
              && ((((board >>> i) ^ (board >>> j)) & 1) == 0) == equal) {
              ++count;
            }
          }
          if (count > 1) {
            ++bad;
          }
        }
      }
      if (bad == exceptions) {
        ++total;
      }
    }
    return total;
  }

  public void testCounts() {
    for (final Directions dirs : Directions.values()) {
      for (int k = 1; k <= 2; ++k) {
        for (int type = 0; type < 3; ++type) {
          final Sequence seq = new NeighborExceptionSequence(3, dirs, type != 0, type == 2, k, 0, 1);
          for (int h = 1; h <= 3; ++h) {
            assertEquals(Z.valueOf(direct(h, dirs, type != 0, type == 2, k)), seq.next());
          }
        }
      }
    }
  }
}
