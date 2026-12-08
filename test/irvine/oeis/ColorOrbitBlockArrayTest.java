package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for canonical color-orbit counts of block arrays.
 * @author Gregory Morse
 */
public class ColorOrbitBlockArrayTest extends TestCase {

  private long literal(final int[] grid, final int width, final int alphabet,
                       final boolean allColors, final int rule, final int at, final int used) {
    if (at == grid.length) {
      return !allColors || used == alphabet ? 1 : 0;
    }
    long count = 0;
    for (int color = 0; color < Math.min(alphabet, used + 1); ++color) {
      if (at >= width && at % width != 0) {
        final int colors = (1 << color) | (1 << grid[at - 1]) | (1 << grid[at - width]) | (1 << grid[at - width - 1]);
        if ((rule & (1 << Integer.bitCount(colors))) == 0) {
          continue;
        }
      }
      grid[at] = color;
      count += literal(grid, width, alphabet, allColors, rule, at + 1, Math.max(used, color + 1));
    }
    return count;
  }

  public void testLiteral() {
    for (int alphabet = 2; alphabet <= 4; ++alphabet) {
      for (final boolean all : new boolean[] {false, true}) {
        for (final int[] rule : new int[][] {{1}, {2}, {3}, {4}, {1, 2}, {2, 4}, {1, 3, 4}, {1, 2, 3, 4}}) {
          int mask = 0;
          for (final int n : rule) {
            mask |= 1 << n;
          }
          final ColorOrbitBlockArray array = new ColorOrbitBlockArray(alphabet, all, rule);
          for (int h = 2; h <= 3; ++h) {
            for (int w = 2; w <= 3; ++w) {
              final Z count = Z.valueOf(literal(new int[h * w], w, alphabet, all, mask, 0, 0));
              assertEquals(count, array.matrixElement(h, w));
              assertEquals(count, array.matrixElement(w, h));
            }
          }
        }
      }
    }
  }

  public void testCarries() {
    final long height = 50;
    final int width = 4;
    final BlockConstraintArray four = new BlockConstraintArray(1, 2, 2, 4,
      BlockConstraintArray.Rule.DISTINCT_VALUES, false, 1, 3, 4);
    final Z labelled = four.matrixElement(height, width);
    // At most two colors permit only constant grids in this rule.
    final Z expected = labelled.add(6 * 2 + 8).divide(24);
    assertTrue(expected.bitLength() > 58);
    assertEquals(expected, new ColorOrbitBlockArray(4, false, 1, 3, 4).matrixElement(height, width));
  }

  private long symmetric(final int[][] grid, final int alphabet, final boolean allColors,
                         final int rule, final int row, final int col, final int used) {
    if (row == grid.length) {
      if (allColors && used != alphabet) {
        return 0;
      }
      for (int i = 1; i < row; ++i) {
        for (int j = 1; j < row; ++j) {
          final int colors = (1 << grid[i][j]) | (1 << grid[i - 1][j]) | (1 << grid[i][j - 1]) | (1 << grid[i - 1][j - 1]);
          if ((rule & (1 << Integer.bitCount(colors))) == 0) {
            return 0;
          }
        }
      }
      return 1;
    }
    if (col > row) {
      return symmetric(grid, alphabet, allColors, rule, row + 1, 0, used);
    }
    long count = 0;
    for (int a = 0; a < Math.min(alphabet, used + 1); ++a) {
      grid[row][col] = a;
      grid[col][row] = a;
      count += symmetric(grid, alphabet, allColors, rule, row, col + 1, Math.max(used, a + 1));
    }
    return count;
  }

  public void testSymmetric() {
    for (int alphabet = 2; alphabet <= 5; ++alphabet) {
      for (final boolean all : new boolean[] {false, true}) {
        for (final int[] rule : new int[][] {{1, 2}, {2, 3}, {1, 3, 4}, {4}}) {
          int mask = 0;
          for (final int n : rule) {
            mask |= 1 << n;
          }
          final ColorOrbitBlockArray array = new ColorOrbitBlockArray(alphabet, all, rule);
          for (int side = 2; side <= 4; ++side) {
            final Z expected = Z.valueOf(symmetric(new int[side][side], alphabet, all, mask, 0, 0, 0));
            assertEquals(expected, array.symmetricSquare(side - 1));
          }
        }
      }
    }
  }

  public void testCyclic() {
    // Exactly two colors in the three independent positions at side two.
    // There are three equality relations, times 4*3 distinct label choices.
    assertEquals(Z.NINE, new ColorOrbitBlockArray(4, 2).symmetricSquare(1));
    assertEquals(Z.valueOf(24), new ColorOrbitBlockArray(5, 4).matrixElement(2, 2));
    assertEquals(Z.ONE, new ColorOrbitBlockArray(5, false, 4).matrixElement(2, 2));
  }
}
