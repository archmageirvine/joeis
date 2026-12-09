package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for grid displacement permutations.
 * @author Gregory Morse
 */
public class GridDisplacementPermutationTest extends TestCase {

  private long brute(final int rows, final int columns, final int[][] moves, final int source, final int used) {
    if (source == rows * columns) {
      return 1;
    }
    long count = 0;
    for (final int[] move : moves) {
      final int row = source / columns + move[0];
      final int column = source % columns + move[1];
      if (row >= 0 && row < rows && column >= 0 && column < columns) {
        final int bit = 1 << (row * columns + column);
        if ((used & bit) == 0) {
          count += brute(rows, columns, moves, source + 1, used | bit);
        }
      }
    }
    return count;
  }

  public void testDirectedMoves() {
    final int[][] moves = {{0, 0}, {0, 1}, {0, -2}, {1, 0}, {-1, 1}};
    for (int rows = 1; rows <= 4; ++rows) {
      for (int columns = 1; columns <= 4; ++columns) {
        assertEquals(Z.valueOf(brute(rows, columns, moves, 0, 0)),
          GridDisplacementPermutation.count(rows, columns, moves));
      }
    }
  }

  public void testBoundary() {
    assertEquals(Z.ONE, GridDisplacementPermutation.count(0, 5));
    assertEquals(Z.ZERO, GridDisplacementPermutation.count(3, 5, new int[] {0, 1}));
    assertEquals(Z.ONE, GridDisplacementPermutation.count(3, 5, new int[] {0, 0}));
    assertEquals(Z.ONE, GridDisplacementPermutation.count(1, 10, new int[] {0, 0}, new int[] {1, 0}));
    assertEquals(Z.TWO, GridDisplacementPermutation.count(1, 4,
      new int[] {0, 0}, new int[] {0, 3}, new int[] {0, -3}));
  }

  public void testTwoWayMoves() {
    final int[][] moves = {{-2, 0}, {2, 0}, {0, -2}, {0, 2}, {1, 1}, {-1, -1}};
    for (int rows = 1; rows <= 3; ++rows) {
      for (int columns = 1; columns <= 4; ++columns) {
        assertEquals(Z.valueOf(brute(rows, columns, moves, 0, 0)),
          GridDisplacementPermutation.count(rows, columns, moves));
      }
    }
  }

  public void testStripStream() {
    final int[][] moves = {{0, 0}, {-2, 0}, {2, 0}, {1, 1}, {-1, -1}};
    final Sequence columns = new GridDisplacementPermutation(1, 3, 0, false, moves);
    final Sequence rows = new GridDisplacementPermutation(1, 3, 0, true, moves);
    for (int n = 0; n <= 4; ++n) {
      assertEquals(Z.valueOf(brute(3, n, moves, 0, 0)), columns.next());
      assertEquals(Z.valueOf(brute(n, 3, moves, 0, 0)), rows.next());
    }
  }
}
