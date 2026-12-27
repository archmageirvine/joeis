package irvine.oeis.a328;

import java.util.BitSet;

import irvine.math.lattice.Lattice;
import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.GreedySpiralWalk;

/**
 * A328794 Squares visited by a knight moving on a binary numbered single-digit square-spiral board where the knight moves to the smallest numbered unvisited square; the minimum distance from the origin is used if the square numbers are equal; the smallest spiral number ordering is used if the distances are equal.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A328794 extends FiniteSequence {

  /** Construct the sequence. */
  public A328794() {
    super(0, FINITE, new int[0]);
    final Lattice board = Lattices.KNIGHT;
    final BitSet seen = new BitSet();
    final StringBuilder digits = new StringBuilder("0");
    int next = 1;
    long point = board.origin();
    int current = 0;
    while (current >= 0) {
      seen.set(current);
      add(Z.valueOf(digits.charAt(current) - '0'));
      int best = -1;
      long bestPoint = 0;
      long minimum = Long.MAX_VALUE;
      for (int k = 0; k < board.neighbourCount(point); ++k) {
        final long candidate = board.neighbour(point, k);
        final int index = GreedySpiralWalk.number(board, candidate) - 1;
        if (!seen.get(index)) {
          while (digits.length() <= index) {
            digits.append(Integer.toBinaryString(next++));
          }
          final long x = board.ordinate(candidate, 0);
          final long y = board.ordinate(candidate, 1);
          final long distance = x * x + y * y;
          if (best < 0 || digits.charAt(index) < digits.charAt(best)
            || (digits.charAt(index) == digits.charAt(best) && (distance < minimum || (distance == minimum && index < best)))) {
            best = index;
            bestPoint = candidate;
            minimum = distance;
          }
        }
      }
      point = bestPoint;
      current = best;
    }
  }
}
