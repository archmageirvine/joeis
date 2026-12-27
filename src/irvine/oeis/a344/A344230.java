package irvine.oeis.a344;

import java.util.BitSet;
import java.util.function.LongToIntFunction;

import irvine.math.lattice.Lattice;
import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A344230 Squares visited by a knight (chess piece) moving to the lowest-numbered unvisited square at each step on a semi-infinite chessboard numbered by starting in the lower left and filling in squares in a counterclockwise way moving to the bottom leftmost unnumbered square when the edge of the board is encountered.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A344230 extends FiniteSequence {

  protected A344230(final LongToIntFunction label) {
    super(1, FINITE, new int[0]);
    final Lattice board = Lattices.KNIGHT;
    final BitSet seen = new BitSet();
    long point = board.toPoint(0, 0);
    int current = 1;
    while (current != Integer.MAX_VALUE) {
      seen.set(current);
      add(Z.valueOf(current));
      final long start = point;
      current = Integer.MAX_VALUE;
      for (int k = 0; k < board.neighbourCount(start); ++k) {
        final long next = board.neighbour(start, k);
        if (board.ordinate(next, 0) >= 0 && board.ordinate(next, 1) >= 0) {
          final int n = label.applyAsInt(next);
          if (n < current && !seen.get(n)) {
            current = n;
            point = next;
          }
        }
      }
    }
  }

  /** Construct the sequence. */
  public A344230() {
    this(p -> {
      final long x = Lattices.KNIGHT.ordinate(p, 0);
      final long y = Lattices.KNIGHT.ordinate(p, 1);
      return Math.toIntExact(x > y ? x * x + 1 + y : (y + 1) * (y + 1) - x);
    });
  }
}
