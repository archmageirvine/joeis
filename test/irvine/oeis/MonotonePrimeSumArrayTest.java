package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for monotone prime block sums.
 * @author Gregory Morse
 */
public class MonotonePrimeSumArrayTest extends TestCase {

  private int block(final int[][] grid, final int i, final int j) {
    return grid[i][j] + grid[i - 1][j] + grid[i][j - 1] + grid[i - 1][j - 1];
  }

  private long literal(final int[][] grid, final int q, final int at) {
    final int width = grid[0].length;
    if (at == grid.length * width) {
      return 1;
    }
    final int i = at / width;
    final int j = at % width;
    long count = 0;
    for (int a = 0; a < q; ++a) {
      grid[i][j] = a;
      if (i > 0 && j > 0) {
        final int b = block(grid, i, j);
        if (!Z.valueOf(b).isPrime() || i > 1 && block(grid, i - 1, j) > b || j > 1 && block(grid, i, j - 1) > b) {
          continue;
        }
      }
      count += literal(grid, q, at + 1);
    }
    return count;
  }

  public void testLiteral() {
    for (int q = 2; q <= 4; ++q) {
      final MonotonePrimeSumArray array = new MonotonePrimeSumArray(q);
      for (int h = 2; h <= 3; ++h) {
        for (int w = 2; w <= 4; ++w) {
          final Z count = Z.valueOf(literal(new int[h][w], q, 0));
          assertEquals(count, array.matrixElement(h, w));
          assertEquals(count, array.matrixElement(w, h));
        }
      }
    }
  }
}
