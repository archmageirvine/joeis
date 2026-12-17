package irvine.oeis;

import java.util.BitSet;
import java.util.function.LongBinaryOperator;

import irvine.math.lattice.Lattice;
import irvine.math.z.Z;

/**
 * Walk on the square spiral until trapped, breaking ties by spiral number.
 * @author Gregory Morse
 */
public class GreedySpiralWalk extends FiniteSequence {

  /**
   * Number of a square, with 1 at the origin and 2 to its right.
   * @param board lattice
   * @param point square
   * @return spiral number
   */
  public static int number(final Lattice board, final long point) {
    final long x = board.ordinate(point, 0);
    final long y = board.ordinate(point, 1);
    final long r = Math.max(Math.abs(x), Math.abs(y));
    final long side = 2 * r + 1;
    final long back;
    if (y == -r) {
      back = r - x;
    } else if (x == -r) {
      back = 3 * r + y;
    } else if (y == r) {
      back = 5 * r + x;
    } else {
      back = 7 * r - y;
    }
    return Math.toIntExact(side * side - back);
  }

  /**
   * Construct the walk.
   * @param board allowed moves
   * @param turn require a change of direction
   * @param score score of a move from one spiral number to another (lower is better, Long.MAX_VALUE excludes a move)
   */
  protected GreedySpiralWalk(final Lattice board, final boolean turn, final LongBinaryOperator score) {
    super(1, FINITE, new Z[0]);
    final BitSet seen = new BitSet();
    long point = board.toPoint(0, 0);
    int current = 1;
    int previous = -1;
    while (current != 0) {
      add(Z.valueOf(current));
      seen.set(current);
      int best = 0;
      int direction = -1;
      long minimum = Long.MAX_VALUE;
      for (int k = 0; k < board.neighbourCount(point); ++k) {
        if (!turn || k != previous) {
          final int candidate = number(board, board.neighbour(point, k));
          if (!seen.get(candidate)) {
            final long cost = score.applyAsLong(current, candidate);
            if (cost != Long.MAX_VALUE && (cost < minimum || (cost == minimum && candidate < best))) {
              minimum = cost;
              best = candidate;
              direction = k;
            }
          }
        }
      }
      if (direction >= 0) {
        point = board.neighbour(point, direction);
      }
      previous = direction;
      current = best;
    }
  }
}
