package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check skew grid orientations and the fixed starting vertex.
 * @author Gregory Morse
 */
public class SkewGridColoringsTest extends TestCase {

  private long cube(final int[] board, final int w, final int pos) {
    if (pos == board.length) {
      return 1;
    }
    long count = 0;
    for (int v = 0; v < 8; ++v) {
      if ((pos % w == 0 || Integer.bitCount(v ^ board[pos - 1]) == 1)
        && (pos < w || pos % w == w - 1 || Integer.bitCount(v ^ board[pos - w + 1]) == 1)) {
        board[pos] = v;
        count += cube(board, w, pos + 1);
      }
    }
    return count;
  }

  public void testCube() {
    final Sequence s = new SkewGridColorings(SkewGridColorings.cube(), -1, true);
    for (int d = 2; d <= 7; ++d) {
      for (int h = 1; h < d; ++h) {
        final int w = d - h;
        assertEquals(Z.valueOf(cube(new int[h * w], w, 1)), s.next());
      }
    }
  }

  public void testLongBoard() {
    final Sequence s = new SkewGridColorings(SkewGridColorings.cube(), -3, true);
    for (int w = 1; w <= 6; ++w) {
      assertEquals(Z.valueOf(cube(new int[3 * w], w, 1)), s.next());
    }
  }

  public void testStrips() {
    final SkewGridColorings.Target target = SkewGridColorings.petersen(8, 2);
    final Sequence s = new SkewGridColorings(target, -1, false);
    final Sequence rows = new SkewGridColorings(target, -3, false);
    final Sequence cols = new SkewGridColorings(target, 3, false);
    for (int d = 2; d <= 10; ++d) {
      for (int h = 1; h < d; ++h) {
        final Z value = s.next();
        if (h == 3) {
          assertEquals(value, rows.next());
        }
        if (d - h == 3) {
          assertEquals(value, cols.next());
        }
      }
    }
  }
}
