package irvine.oeis;

import junit.framework.TestCase;

/**
 * Tests color orbits by generating restricted growth strings in row order.
 * @author Gregory Morse
 */
public class CylinderColoringsTest extends TestCase {

  private long count(final int[] grid, final int width, final int q, final int pos, final int used) {
    if (pos == grid.length) {
      return 1;
    }
    long sum = 0;
    for (int c = 0; c < Math.min(q, used + 1); ++c) {
      if ((pos < width || grid[pos - width] != c)
        && (pos % width == 0 || grid[pos - 1] != c)
        && (pos % width != width - 1 || grid[pos - width + 1] != c)) {
        grid[pos] = c;
        sum += count(grid, width, q, pos + 1, Math.max(used, c + 1));
      }
    }
    return sum;
  }

  public void testBothDirections() {
    for (int q = 2; q <= 5; ++q) {
      for (int w = 2; w <= 4; ++w) {
        final Sequence fixed = new CylinderColorings(q, w, false);
        final Sequence variable = new CylinderColorings(q, w, true);
        for (int n = 1; n <= 3; ++n) {
          assertEquals(count(new int[w * n], w, q, 0, 0), fixed.next().longValueExact());
          assertEquals(count(new int[w * (n + 1)], n + 1, q, 0, 0), variable.next().longValueExact());
        }
      }
    }
  }
}
