package irvine.oeis.ca;

import irvine.math.z.Z;
import irvine.oeis.ca.ElementaryTriangularAutomaton.Output;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class ElementaryTriangularAutomatonTest extends TestCase {

  private void check(final int rule, final int steps) {
    final ElementaryTriangularAutomaton center = new ElementaryTriangularAutomaton(rule, Output.CENTER);
    final ElementaryTriangularAutomaton neighbor = new ElementaryTriangularAutomaton(rule, Output.NEIGHBOR);
    final ElementaryTriangularAutomaton second = new ElementaryTriangularAutomaton(rule, Output.SECOND_NEIGHBOR);
    final ElementaryTriangularAutomaton pop = (rule & 1) == 0 ? new ElementaryTriangularAutomaton(rule, Output.POPULATION) : null;
    final int mid = steps + 2;
    final int size = 2 * mid + 1;
    int[][][] cells = new int[2][size][size];
    int[][][] next = new int[2][size][size];
    cells[0][mid][mid] = 1;
    int total = 1;
    for (int n = 0; n <= steps; ++n) {
      assertEquals(Z.valueOf(cells[0][mid][mid]), center.next());
      assertEquals(Z.valueOf(cells[1][mid][mid]), neighbor.next());
      assertEquals(Z.valueOf(cells[0][mid + 1][mid]), second.next());
      if (pop != null) {
        assertEquals(Z.valueOf(total), pop.next());
      }
      total = 0;
      for (int side = 0; side < 2; ++side) {
        final int shift = 1 - 2 * side;
        final int[][] other = cells[1 - side];
        for (int x = 1; x < size - 1; ++x) {
          for (int y = 1; y < size - 1; ++y) {
            final int count = other[x][y] + other[x + shift][y] + other[x][y + shift];
            next[side][x][y] = rule >>> (4 * cells[side][x][y] + count) & 1;
            total += next[side][x][y];
          }
        }
      }
      final int[][][] tmp = cells;
      cells = next;
      next = tmp;
    }
  }

  public void testSlice() {
    final ElementaryTriangularAutomaton slice = new ElementaryTriangularAutomaton(58, Output.SLICE);
    assertEquals(Z.ONE, slice.next());
    assertEquals(Z.THREE, slice.next());
    assertEquals(Z.valueOf(6), slice.next());
  }

  public void testRules() {
    for (int rule = 0; rule < 256; ++rule) {
      check(rule, 8);
    }
    check(54, 140);
  }
}
