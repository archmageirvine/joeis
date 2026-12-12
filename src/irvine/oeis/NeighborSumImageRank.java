package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * Ranks of the binary maps comparing a cell with the sum of its neighbors.
 * The equality indicator adds a constant vector and does not change the rank.
 * @author Gregory Morse
 */
public final class NeighborSumImageRank {

  /** Affine constraints on the same binary neighborhood maps. */
  public enum Constraint {
    /** Each cell differs from the sum of its diagonal neighbors. */
    DIAGONALS,
    /** Each cell differs from the sum of its king neighbors. */
    KING,
    /** Each cell differs from the sum of its knight neighbors. */
    KNIGHT,
    /** The sums of rook neighbors alternate between adjacent cells. */
    ROOK_ALTERNATION
  }

  @FunctionalInterface
  private interface Neighborhood {
    boolean includes(int dr, int dc);
  }

  private NeighborSumImageRank() {
  }

  /**
   * Return the base-2 logarithm of the number of equality masks.
   * @param rows number of rows
   * @param cols number of columns
   * @param directions neighbor directions
   * @return the rank over GF(2)
   */
  public static Z rank(final int rows, final int cols, final Directions directions) {
    if (cols > rows) {
      return rank(cols, rows, directions.transpose());
    }
    return Z.valueOf(reduce(rows, cols, 1, directions::includes, false) >>> 2);
  }

  private static long reduce(final int rows, final int cols, final int radius, final Neighborhood neighbor,
                             final boolean alternating) {
    final int span = Math.multiplyExact(radius, Math.addExact(cols, 1));
    final int band = Math.addExact(Math.multiplyExact(2, span), 1);
    final int area = Math.multiplyExact(rows, cols);
    final int[] index = new int[band];
    final int[] constants = new int[band];
    final Z[] pivot = new Z[band];
    int rank = 0;
    int possible = 3;
    for (int cell = 0; cell < area; ++cell) {
      final int r = cell / cols;
      final int c = cell % cols;
      final int lo = Math.max(0, cell - span);
      Z row = alternating ? Z.ZERO : Z.ONE.shiftLeft(cell - lo);
      // In the alternating case, eliminate both possible checkerboards
      // at once, with one bit for each right-hand side.
      int rhs = alternating ? 1 << (1 - ((r + c) & 1)) : 0;
      for (int dr = -radius; dr <= radius; ++dr) {
        for (int dc = -radius; dc <= radius; ++dc) {
          final int y = r + dr;
          final int x = c + dc;
          if (y >= 0 && y < rows && x >= 0 && x < cols && neighbor.includes(dr, dc)) {
            row = row.setBit(y * cols + x - lo);
          }
        }
      }
      // Earlier pivots cannot extend beyond the current right boundary.
      // A ring of one band therefore retains every pivot still in use.
      while (!row.isZero()) {
        final int low = row.getLowestSetBit();
        final int column = lo + low;
        final int slot = column % band;
        if (pivot[slot] == null || index[slot] != column) {
          index[slot] = column;
          pivot[slot] = row.shiftRight(low);
          constants[slot] = rhs;
          ++rank;
          break;
        }
        row = row.xor(pivot[slot].shiftLeft(low));
        rhs ^= constants[slot];
      }
      if (row.isZero()) {
        possible &= ~rhs;
      }
    }
    return 4L * rank + possible;
  }

  /**
   * Return the logarithm of the number of arrays satisfying a binary constraint.
   * @param rows number of rows
   * @param cols number of columns
   * @param constraint the local constraint
   * @return the base-2 logarithm
   */
  public static Z logCount(final int rows, final int cols, final Constraint constraint) {
    if (cols > rows) {
      return logCount(cols, rows, constraint);
    }
    final long result;
    switch (constraint) {
      case ROOK_ALTERNATION:
        result = reduce(rows, cols, 1, (dr, dc) -> Math.abs(dr) + Math.abs(dc) == 1, true);
        break;
      case DIAGONALS:
        result = reduce(rows, cols, 1, (dr, dc) -> dr != 0 && dc != 0, false);
        break;
      case KNIGHT:
        result = reduce(rows, cols, 2, (dr, dc) -> Math.abs(dr) + Math.abs(dc) == 3, false);
        break;
      default:
        result = reduce(rows, cols, 1, Directions.KING::includes, false);
        break;
    }
    // For the inequality constraints, I + A is symmetric with diagonal 1.
    // Thus every kernel vector has even weight, so the all-ones RHS is possible.
    final int possible = (int) (result & 3);
    if (possible == 0) {
      throw new ArithmeticException("No satisfying arrays");
    }
    final int extra = constraint == Constraint.ROOK_ALTERNATION && possible == 3 ? 1 : 0;
    return Z.valueOf((long) rows * cols - (result >>> 2) + extra);
  }
}
