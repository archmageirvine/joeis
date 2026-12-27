package irvine.oeis.a351;

import java.util.BitSet;

import irvine.math.lattice.Lattice;
import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.GreedySpiralWalk;

/**
 * A351043 Lexicographically earliest non-extendable Racetrack trajectory (using von Neumann neighborhood) on spiral on infinite square grid.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A351043 extends FiniteSequence {

  /** Construct the sequence. */
  public A351043() {
    super(0, FINITE, new int[0]);
    final Lattice board = Lattices.Z2;
    final BitSet seen = new BitSet();
    long x = 0;
    long y = 0;
    long dx = 0;
    long dy = 0;
    int current = 0;
    while (current != Integer.MAX_VALUE) {
      seen.set(current);
      add(Z.valueOf(current));
      final long target = board.toPoint(x + dx, y + dy);
      current = Integer.MAX_VALUE;
      for (int k = -1; k < board.neighbourCount(target); ++k) {
        final long point = k < 0 ? target : board.neighbour(target, k);
        final int label = GreedySpiralWalk.number(board, point) - 1;
        if (label < current && !seen.get(label)) {
          current = label;
          dx = board.ordinate(point, 0) - x;
          dy = board.ordinate(point, 1) - y;
        }
      }
      x += dx;
      y += dy;
    }
  }
}
