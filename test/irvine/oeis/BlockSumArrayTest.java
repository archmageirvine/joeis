package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for the packed block-sum transfer.
 * @author Gregory Morse
 */
public class BlockSumArrayTest extends TestCase {

  private long literal(final int[][] grid, final int alphabet, final int mask, final int at) {
    final int cols = grid[0].length;
    if (at == grid.length * cols) {
      return 1;
    }
    final int row = at / cols;
    final int col = at % cols;
    long count = 0;
    for (int x = 0; x < alphabet; ++x) {
      if (row == 0 || col == 0 || (mask & 1 << (x + grid[row - 1][col - 1] + grid[row][col - 1] + grid[row - 1][col])) != 0) {
        grid[row][col] = x;
        count += literal(grid, alphabet, mask, at + 1);
      }
    }
    return count;
  }

  public void testLiteral() {
    for (final int[] rule : new int[][] {{1, 3}, {2, 3, 5, 7}, {4, 5, 6, 7, 8}, {0}}) {
      int mask = 0;
      for (final int sum : rule) {
        mask |= 1 << sum;
      }
      final BlockSumArray array = new BlockSumArray(1, 2, 2, 3, 1, rule);
      for (int h = 2; h <= 3; ++h) {
        for (int w = 2; w <= 4; ++w) {
          final Z count = Z.valueOf(literal(new int[h][w], 3, mask, 0));
          assertEquals(count, array.matrixElement(h, w));
          assertEquals(count, array.matrixElement(w, h));
        }
      }
    }
  }

  public void testCarries() {
    final int[] full = {0, 1, 2, 3, 4, 5, 6, 7, 8};
    final BlockSumArray array = new BlockSumArray(1, 2, 2, 3, 1, full);
    assertEquals(Z.THREE.pow(186), array.matrixElement(6, 31));
    final BlockConstraintArray reference = new BlockConstraintArray(1, 2, 2, 3, BlockConstraintArray.Rule.SUM_PRIME, false);
    final BlockSumArray prime = new BlockSumArray(1, 2, 2, 3, 1, 2, 3, 5, 7);
    assertEquals(reference.matrixElement(5, 28), prime.matrixElement(5, 28));
  }

  public void testComplement() {
    // Both an odd and an even alphabet, with counts crossing limb boundaries.
    for (int q = 3; q <= 4; ++q) {
      final int[] allowed = new int[4 * (q - 1)];
      for (int k = 0; k < allowed.length; ++k) {
        allowed[k] = k + (k < 2 * (q - 1) ? 0 : 1);
      }
      final BlockSumArray compact = new BlockSumArray(1, 2, 2, q, 1, allowed);
      final BlockConstraintArray reference = new BlockConstraintArray(1, 2, 2, q, BlockConstraintArray.Rule.SUM, false, allowed);
      assertEquals(reference.matrixElement(5, 26), compact.matrixElement(26, 5));
      assertEquals(reference.matrixElement(4, 17), compact.matrixElement(17, 4));
      assertEquals(reference.matrixElement(5, 29), compact.matrixElement(29, 5));
    }
  }

  private long symmetric(final int[][] grid, final int alphabet, final int row, final int col) {
    if (row == grid.length) {
      for (int i = 1; i < row; ++i) {
        for (int j = 1; j < row; ++j) {
          if (grid[i][j] + grid[i - 1][j] + grid[i][j - 1] + grid[i - 1][j - 1] == 2 * (alphabet - 1)) {
            return 0;
          }
        }
      }
      return 1;
    }
    if (col == grid.length) {
      return symmetric(grid, alphabet, row + 1, row + 1);
    }
    long count = 0;
    for (int x = 0; x < alphabet; ++x) {
      grid[row][col] = x;
      grid[col][row] = x;
      count += symmetric(grid, alphabet, row, col + 1);
    }
    return count;
  }

  public void testSymmetric() {
    for (int q = 2; q <= 4; ++q) {
      final int[] allowed = new int[4 * (q - 1)];
      for (int k = 0; k < allowed.length; ++k) {
        allowed[k] = k + (k < 2 * (q - 1) ? 0 : 1);
      }
      final BlockSumArray array = new BlockSumArray(1, 2, 2, q, 2, allowed);
      for (int side = 2; side <= 4; ++side) {
        assertEquals(Z.valueOf(symmetric(new int[side][side], q, 0, 0) / 2), array.symmetric(side));
      }
    }
  }
}
