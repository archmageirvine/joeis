package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for equal-frequency directed path arrays.
 * @author Gregory Morse
 */
public class BalancedNeighborPathArrayTest extends TestCase {

  private static long literal(final int rows, final int columns, final int[] remaining, final int[] cells,
                              final int pos, final BalancedNeighborPathArray.Direction direction) {
    if (pos == cells.length) {
      return 1;
    }
    final int r = pos / columns;
    final int c = pos % columns;
    final int predecessor;
    switch (direction) {
      case NORTH:
        predecessor = r > 0 ? pos - columns : -1;
        break;
      case WEST:
        predecessor = c > 0 ? pos - 1 : -1;
        break;
      default:
        predecessor = r > 0 && c + 1 < columns ? pos - columns + 1 : -1;
        break;
    }
    long result = 0;
    for (int label = 0; label < rows; ++label) {
      if (remaining[label] > 0 && (predecessor < 0 || Math.floorMod(label - cells[predecessor], rows) <= 1)) {
        --remaining[label];
        cells[pos] = label;
        result += literal(rows, columns, remaining, cells, pos + 1, direction);
        ++remaining[label];
      }
    }
    return result;
  }

  private static Z literal(final int rows, final int columns, final BalancedNeighborPathArray.Direction direction) {
    final int[] remaining = new int[rows];
    Arrays.fill(remaining, columns);
    --remaining[0];
    return Z.valueOf(literal(rows, columns, remaining, new int[rows * columns], 1, direction));
  }

  public void testIndependentPathProducts() {
    for (final BalancedNeighborPathArray.Direction direction : BalancedNeighborPathArray.Direction.values()) {
      final BalancedNeighborPathArray a = new BalancedNeighborPathArray(direction);
      for (int rows = 1; rows <= 4; ++rows) {
        for (int columns = 1; columns <= 12 / rows; ++columns) {
          assertEquals(literal(rows, columns, direction), a.matrixElement(rows, columns));
        }
      }
      assertEquals(literal(4, 2, direction), a.matrixElement(4, 2));
    }
  }

  public void testAntidiagonalIndexing() {
    final Sequence a = new BalancedNeighborPathArray(BalancedNeighborPathArray.Direction.WEST);
    for (final long expected : new long[] {1, 1, 1, 1, 3, 2, 1, 10, 7, 6}) {
      assertEquals(Z.valueOf(expected), a.next());
    }
  }
}
