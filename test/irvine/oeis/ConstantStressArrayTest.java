package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for constant-stress rectangle counts.
 * @author Gregory Morse
 */
public class ConstantStressArrayTest extends TestCase {

  private long literal(final int[] grid, final int cols, final int bound, final int stress,
                       final boolean tilted, final int at) {
    if (at == grid.length) {
      return 1;
    }
    long total = 0;
    for (int x = 0; x <= bound; ++x) {
      final boolean left = at % cols != 0;
      final boolean above = at >= cols;
      if (tilted && ((left && x == grid[at - 1]) || (above && x == grid[at - cols]))) {
        continue;
      }
      if (left && above && Math.abs(x + grid[at - cols - 1] - grid[at - cols] - grid[at - 1]) != stress) {
        continue;
      }
      grid[at] = x;
      total += literal(grid, cols, bound, stress, tilted, at + 1);
    }
    return total;
  }

  public void testLiteral() {
    for (int bound = 1; bound <= 7; ++bound) {
      for (int stress = bound / 2 + 1; stress <= bound; ++stress) {
        for (final boolean tilted : new boolean[] {false, true}) {
          final ConstantStressArray rule = new ConstantStressArray(bound, stress, tilted);
          for (int rows = 2; rows <= 3; ++rows) {
            for (int cols = 2; cols <= 4; ++cols) {
              final long expected = literal(new int[rows * cols], cols, bound, stress, tilted, 0);
              assertEquals(Z.valueOf(expected), rule.count(rows, cols));
              assertEquals(Z.valueOf(expected), rule.count(cols, rows));
            }
          }
        }
      }
    }
  }
}
