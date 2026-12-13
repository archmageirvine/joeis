package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import junit.framework.TestCase;

/**
 * Tests for binary arrays with constraints on their neighborhoods.
 * @author Gregory Morse
 */
public class KingNeighborTableTest extends TestCase {

  private static final int[] MASKS = {15, 7, 11, 13, 14, 3, 9, 10, 12};

  private static long brute(final int rows, final int cols, final int directions, final boolean equal, final boolean onesOnly, final int allowed) {
    long result = 0;
    for (int bits = 0; bits < 1 << (rows * cols); bits += onesOnly ? 1 : 2) {
      boolean valid = true;
      for (int i = 0; i < rows * cols && valid; ++i) {
        if (onesOnly && (bits & (1 << i)) == 0) {
          continue;
        }
        int count = 0;
        for (int j = 0; j < rows * cols; ++j) {
          final int dr = j / cols - i / cols;
          final int dc = j % cols - i % cols;
          if (i != j && Math.abs(dr) <= 1 && Math.abs(dc) <= 1) {
            final int direction = dr == 0 ? 1 : dc == 0 ? 2 : dr == dc ? 4 : 8;
            if ((directions & direction) != 0 && ((((bits >>> i) ^ (bits >>> j)) & 1) == 0) == equal) {
              ++count;
            }
          }
        }
        valid = (allowed & (1 << count)) != 0;
      }
      if (valid) {
        ++result;
      }
    }
    return result;
  }

  public void testFrontierAndTranspose() {
    final Directions[] directions = Directions.values();
    for (int d = 0; d < directions.length; ++d) {
      for (final boolean equal : new boolean[] {false, true}) {
        final KingNeighborTable table = new KingNeighborTable(directions[d], equal, 0, 1, 3);
        for (int n = 1; n <= 3; ++n) {
          for (int k = 1; k <= 4; ++k) {
            final Z expect = Z.valueOf(brute(n, k, MASKS[d], equal, false, 11));
            assertEquals(expect, table.count(n, k, directions[d]));
            assertEquals(expect, table.matrixElement(n, k));
          }
        }
      }
    }
  }

  public void testOnesOnly() {
    for (final Directions direction : Directions.values()) {
      for (int w = 1; w <= 3; ++w) {
        for (final int[] rule : new int[][] {{0}, {1}, {2}, {0, 2}, {1, 2, 3}}) {
          int mask = 0;
          for (final int k : rule) {
            mask |= 1 << k;
          }
          final Sequence seq = new KingNeighborArray(w, direction, rule);
          for (int h = 1; h <= 4; ++h) {
            assertEquals(Z.valueOf(brute(h, w, MASKS[direction.ordinal()], true, true, mask)), seq.next());
          }
        }
      }
    }
  }

  public void testFrontierOverflow() {
    final KingNeighborTable table = new KingNeighborTable(Directions.KING, true, 0, 1, 2);
    assertEquals(Z.ONE.shiftLeft(69), table.count(70, 1, Directions.KING));
  }
}
