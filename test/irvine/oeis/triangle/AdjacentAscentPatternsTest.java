package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.triangle.AdjacentAscentPatterns.Position;
import irvine.util.Permutation;
import junit.framework.TestCase;

/**
 * Test all three distributions against explicit permutations.
 * @author Gregory Morse
 */
public class AdjacentAscentPatternsTest extends TestCase {

  private int occurrences(final int[] p, final Position pos) {
    int count = 0;
    for (int i = 1; i < p.length; ++i) {
      if (p[i - 1] < p[i]) {
        for (int j = i + 1; j < p.length; ++j) {
          final Position actual = p[j] < p[i - 1] ? Position.BELOW : p[j] > p[i] ? Position.ABOVE : Position.BETWEEN;
          if (pos == actual) {
            ++count;
          }
        }
      }
    }
    return count;
  }

  public void testAll() {
    for (final Position pos : Position.values()) {
      final Sequence triangle = new AdjacentAscentPatterns(0, pos, AdjacentAscentPatterns.ROWS);
      final Sequence diagonal = new AdjacentAscentPatterns(0, pos, AdjacentAscentPatterns.DIAGONAL);
      assertEquals(Z.ONE, diagonal.next());
      final Sequence column = new AdjacentAscentPatterns(3, pos, 1);
      assertEquals(Z.ONE, triangle.next());
      for (int n = 1; n <= 8; ++n) {
        final Permutation perm = new Permutation(n);
        final int[] counts = new int[n * n + 1];
        int max = 0;
        int[] p;
        while ((p = perm.next()) != null) {
          final int k = occurrences(p, pos);
          max = Math.max(max, k);
          ++counts[k];
        }
        for (int k = 0; k <= max; ++k) {
          assertEquals(Z.valueOf(counts[k]), triangle.next());
        }
        assertEquals(Z.valueOf(counts[n]), diagonal.next());
        if (n >= 3) {
          assertEquals(Z.valueOf(counts[1]), column.next());
        }
      }
    }
  }
}
