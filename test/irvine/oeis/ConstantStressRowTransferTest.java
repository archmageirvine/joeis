package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for sparse constant-stress row transfer.
 * @author Gregory Morse
 */
public class ConstantStressRowTransferTest extends TestCase {

  private long literal(final int[][] grid, final int bound, final int stress, final boolean tilted, final int at) {
    final int cols = grid[0].length;
    if (at == grid.length * cols) {
      return 1;
    }
    final int row = at / cols;
    final int col = at % cols;
    long count = 0;
    for (int x = 0; x <= bound; ++x) {
      if ((!tilted || (row == 0 || x != grid[row - 1][col]) && (col == 0 || x != grid[row][col - 1]))
        && (row == 0 || col == 0
          || Math.abs(x + grid[row - 1][col - 1] - grid[row][col - 1] - grid[row - 1][col]) == stress)) {
        grid[row][col] = x;
        count += literal(grid, bound, stress, tilted, at + 1);
      }
    }
    return count;
  }

  public void testLiteral() {
    for (int bound = 1; bound <= 5; ++bound) {
      for (int stress = 1; stress <= bound; ++stress) {
        for (final boolean tilted : new boolean[] {false, true}) {
          final ConstantStressRowTransfer rule = new ConstantStressRowTransfer(bound, stress, tilted);
          for (int cols = 2; cols <= 4; ++cols) {
            final Z total = Z.valueOf(literal(new int[3][cols], bound, stress, tilted, 0));
            assertEquals(total, rule.count(3, cols));
            assertEquals(total, rule.count(cols, 3));
          }
        }
      }
    }
  }

  public void testPromotion() {
    for (final boolean tilted : new boolean[] {false, true}) {
      final Z expected = new ConstantStressArray(5, 3, tilted).count(120, 6);
      assertTrue(expected.bitLength() > 63);
      assertEquals(expected, new ConstantStressRowTransfer(5, 3, tilted).count(120, 6));
    }
  }
}
