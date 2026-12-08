package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the planar transfer against literal 2x2 block placements.
 * @author Gregory Morse
 */
public class PlanarKingStripSequenceTest extends TestCase {

  private long placements(final int h, final int[] rows, final int[] cols, final int i) {
    if (i == rows.length) {
      return 1;
    }
    long result = 0;
    for (int k = 0; k < 4; ++k) {
      final int row = 2 * (i / h) + k / 2;
      final int col = 2 * (i % h) + (k & 1);
      int j = 0;
      while (j < i && (Math.abs(row - rows[j]) > 1 || Math.abs(col - cols[j]) > 1)) {
        ++j;
      }
      if (j == i) {
        rows[i] = row;
        cols[i] = col;
        result += placements(h, rows, cols, i + 1);
      }
    }
    return result;
  }

  public void testPlanar() {
    for (int h = 1; h <= 4; ++h) {
      final PlanarKingStripSequence seq = new PlanarKingStripSequence(h);
      for (int n = 1; n <= 5; ++n) {
        assertEquals(Z.valueOf(placements(h, new int[h * n], new int[h * n], 0)), seq.next());
      }
    }
  }
}
