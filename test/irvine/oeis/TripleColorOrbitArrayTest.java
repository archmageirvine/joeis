package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.TripleColorOrbitArray.Colors;
import junit.framework.TestCase;

/**
 * Check the color-orbit transfer against restricted-growth brute force.
 * @author Gregory Morse
 */
public class TripleColorOrbitArrayTest extends TestCase {

  private static final int[][] DIRECTIONS = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};

  private long brute(final int[] word, final int at, final int seen, final int palette,
                     final int width, final int height, final int[] masks) {
    if (at == width * height) {
      return 1;
    }
    final int row = at / width;
    final int col = at % width;
    long count = 0;
    for (int x = 0; x < Math.min(seen + 1, palette); ++x) {
      word[at] = x;
      boolean ok = true;
      for (int i = 0; i < DIRECTIONS.length; ++i) {
        final int dr = DIRECTIONS[i][0];
        final int dc = DIRECTIONS[i][1];
        if (row >= 2 * dr && col - 2 * dc >= 0 && col - 2 * dc < width) {
          final int step = dr * width + dc;
          final int a = word[at - step];
          final int b = word[at - 2 * step];
          final int colors = 1 + (a != x ? 1 : 0) + (b != a && b != x ? 1 : 0);
          ok &= (masks[i] & (1 << colors)) != 0;
        }
      }
      if (ok) {
        count += brute(word, at + 1, Math.max(seen, x + 1), palette, width, height, masks);
      }
    }
    return count;
  }

  public void testColorOrbits() {
    final Colors t = Colors.TWO;
    final Colors u = Colors.ONE_OR_TWO;
    final Colors v = Colors.TWO_OR_THREE;
    final TripleColorOrbitArray array = new TripleColorOrbitArray(3, v, u, t, t);
    final int[] masks = {12, 6, 4, 4};
    for (int n = 1; n <= 2; ++n) {
      for (int k = 1; k <= 2; ++k) {
        assertEquals(Z.valueOf(brute(new int[(n + 2) * (k + 2)], 0, 0, 3, k + 2, n + 2, masks)), array.matrixElement(n, k));
      }
    }
    assertEquals(Z.valueOf(234), new TripleColorOrbitArray(4, t, t, t, Colors.ANY).matrixElement(1, 1));
    assertEquals(Z.valueOf(238), new TripleColorOrbitArray(4, t, t, u, v).matrixElement(1, 1));
  }
}
