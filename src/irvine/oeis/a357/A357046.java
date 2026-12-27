package irvine.oeis.a357;

import java.util.BitSet;

import irvine.math.lattice.Lattice;
import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.GreedySpiralWalk;

/**
 * A357046 Squares visited by a knight moving on a board covered with horizontal dominoes [m|m], m = 0, 1, 2, ... in a diamond-shaped spiral, when the knight always jumps to the unvisited square with the least number on the corresponding domino.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A357046 extends FiniteSequence {

  private static int domino(final Lattice board, final long point) {
    final long y = board.ordinate(point, 1);
    final long col = board.ordinate(point, 0);
    // Rotate the even-parity (left) endpoints back to a square spiral.
    final long x = col - ((col + y) & 1);
    return GreedySpiralWalk.number(board, board.toPoint((x + y) / 2, (y - x) / 2));
  }

  /** Construct the sequence. */
  public A357046() {
    super(0, FINITE, new int[0]);
    final Lattice board = Lattices.KNIGHT;
    final BitSet seen = new BitSet();
    long point = board.toPoint(0, 0);
    int current = 0;
    while (current != Integer.MAX_VALUE) {
      seen.set(current);
      add(Z.valueOf(current));
      final long start = point;
      int best = Integer.MAX_VALUE;
      current = Integer.MAX_VALUE;
      for (int k = 0; k < board.neighbourCount(start); ++k) {
        final long next = board.neighbour(start, k);
        final int label = GreedySpiralWalk.number(board, next) - 1;
        if (!seen.get(label)) {
          final int d = domino(board, next);
          if (d < best || (d == best && label < current)) {
            current = label;
            best = d;
            point = next;
          }
        }
      }
    }
  }
}
