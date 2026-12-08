package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for additive balanced block support counts.
 * @author Gregory Morse
 */
public class BalancedBlockSupportArrayTest extends TestCase {

  private long literal(final int[] grid, final int width, final int bound, final int at) {
    if (at == grid.length) {
      return 1;
    }
    long count = 0;
    for (int a = 0; a <= bound; ++a) {
      if (at >= width && at % width != 0) {
        final int b = grid[at - 1];
        final int c = grid[at - width];
        final int d = grid[at - width - 1];
        final int nonzero = (a != 0 ? 1 : 0) + (b != 0 ? 1 : 0) + (c != 0 ? 1 : 0) + (d != 0 ? 1 : 0);
        if (a + b + c + d != 2 * bound || nonzero == 2) {
          continue;
        }
      }
      grid[at] = a;
      count += literal(grid, width, bound, at + 1);
    }
    return count;
  }

  public void testLiteral() {
    for (int q = 1; q <= 3; ++q) {
      final BalancedBlockSupportArray array = new BalancedBlockSupportArray(q);
      for (int h = 2; h <= 3; ++h) {
        for (int w = 2; w <= 4; ++w) {
          final Z count = Z.valueOf(literal(new int[h * w], w, q, 0));
          assertEquals(count, array.matrixElement(h, w));
          assertEquals(count, array.matrixElement(w, h));
        }
      }
    }
  }
}
