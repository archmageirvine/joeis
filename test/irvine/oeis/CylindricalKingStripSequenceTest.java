package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Literal enumeration of the small king strips, including the wraparound.
 * @author Gregory Morse
 */
public class CylindricalKingStripSequenceTest extends TestCase {

  private long placements(final int h, final int n, final int[] r, final int[] c, final int i) {
    if (i == r.length) {
      return 1;
    }
    long result = 0;
    for (int k = 0; k < 4; ++k) {
      final int row = 2 * (i / h) + k / 2;
      final int col = 2 * (i % h) + (k & 1);
      int j = 0;
      while (j < i) {
        final int dr = Math.abs(row - r[j]);
        if (Math.min(dr, 2 * n - dr) <= 1 && Math.abs(col - c[j]) <= 1) {
          break;
        }
        ++j;
      }
      if (j == i) {
        r[i] = row;
        c[i] = col;
        result += placements(h, n, r, c, i + 1);
      }
    }
    return result;
  }

  public void testCyclic() {
    for (int h = 1; h <= 3; ++h) {
      final CylindricalKingStripSequence seq = new CylindricalKingStripSequence(h);
      for (int n = 1; n <= 6; ++n) {
        assertEquals(Z.valueOf(placements(h, n, new int[h * n], new int[h * n], 0)), seq.next());
      }
    }
  }
}
