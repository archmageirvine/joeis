package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.TriangularColorPatterns.Orientation;
import junit.framework.TestCase;

/**
 * Test all restricted-growth colorings of the six sites of a triangle of side three.
 * @author Gregory Morse
 */
public class TriangularColorPatternsTest extends TestCase {

  private int count(final int[] a, final int i, final int colors, final int used, final Orientation dir, final int mask) {
    if (i < a.length) {
      int total = 0;
      for (int x = 0; x < Math.min(colors, used + 1); ++x) {
        a[i] = x;
        total += count(a, i + 1, colors, Math.max(used, x + 1), dir, mask);
      }
      return total;
    }
    int equal = 0;
    int different = 0;
    final int[][] triangles = {{0, 1, 2}, {1, 3, 4}, {2, 4, 5}, {1, 2, 4}};
    for (int j = dir == Orientation.INVERTED ? 3 : 0; j < (dir == Orientation.UPRIGHT ? 3 : 4); ++j) {
      final int x = a[triangles[j][0]];
      final int y = a[triangles[j][1]];
      final int z = a[triangles[j][2]];
      if (x == y && y == z) {
        ++equal;
      } else if (x != y && y != z && x != z) {
        ++different;
      }
    }
    return ((mask & 1) == 0 || equal == 1) && ((mask & 2) == 0 || different == 1) ? 1 : 0;
  }

  public void testSmall() {
    for (final Orientation dir : Orientation.values()) {
      for (int colors = 2; colors <= 6; ++colors) {
        for (int mask = 1; mask <= 3; ++mask) {
          final Sequence seq = new TriangularColorPatterns(colors, dir, (mask & 1) != 0, (mask & 2) != 0);
          assertEquals(Z.ZERO, seq.next());
          seq.next();
          assertEquals(Z.valueOf(count(new int[6], 0, colors, 0, dir, mask)), seq.next());
        }
      }
    }
  }
}
