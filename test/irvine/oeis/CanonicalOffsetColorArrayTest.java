package irvine.oeis;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Checks frontier counts against direct restricted-growth colorings of small graphs.
 * @author Gregory Morse
 */
public class CanonicalOffsetColorArrayTest extends TestCase {

  private static long color(final Graph graph, final int[] digits, final int i, final int max) {
    if (i == digits.length) {
      return 1;
    }
    long count = 0;
    for (int c = 0; c <= Math.min(2, max + 1); ++c) {
      boolean valid = true;
      for (int j = 0; j < i; ++j) {
        if (digits[j] == c && graph.isAdjacent(i, j)) {
          valid = false;
          break;
        }
      }
      if (valid) {
        digits[i] = c;
        count += color(graph, digits, i + 1, Math.max(max, c));
      }
    }
    return count;
  }

  private static long brute(final int rows, final int cols, final int[][] moves) {
    final Graph graph = GraphFactory.create(rows * cols);
    for (int r = 0; r < rows; ++r) {
      for (int c = 0; c < cols; ++c) {
        for (final int[] move : moves) {
          final int x = r + move[0];
          final int y = c + move[1];
          if (x >= 0 && x < rows && y >= 0 && y < cols) {
            graph.addEdge(r * cols + c, x * cols + y);
          }
        }
      }
    }
    return color(graph, new int[rows * cols], 0, -1);
  }

  public void testOffsetsAndTranspose() {
    final int[][] moves = {{-2, 1}, {-1, -2}, {0, -1}};
    final CanonicalOffsetColorArray array = new CanonicalOffsetColorArray(1, 1, 1, moves);
    for (int n = 1; n <= 3; ++n) {
      for (int k = 1; k <= 4; ++k) {
        assertEquals(Z.valueOf(brute(n, k, moves)), array.matrixElement(n, k));
      }
    }
  }

  public void testEmptyAndEdgeless() {
    final CanonicalOffsetColorArray array = new CanonicalOffsetColorArray(1, 1, 1);
    assertEquals(Z.ONE, array.matrixElement(0, 3));
    assertEquals(Z.FIVE, array.matrixElement(1, 3));
    assertEquals(Z.valueOf(122), array.matrixElement(2, 3));
  }

  public void testUnrequiredFutureCells() {
    final int[][] moves = {{-1, -1}, {-1, 0}, {-1, 1}};
    final CanonicalOffsetColorArray array = new CanonicalOffsetColorArray(1, 1, 1, moves);
    final Z first = Z.valueOf(brute(3, 3, moves));
    assertEquals(first, array.matrixElement(3, 3));
    assertEquals(Z.valueOf(brute(4, 3, moves)), array.matrixElement(4, 3));
    assertEquals(first, array.matrixElement(3, 3));
  }
}
