package irvine.oeis.a336;

import java.util.BitSet;

import irvine.factor.prime.Fast;
import irvine.math.lattice.Lattice;
import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.GreedySpiralWalk;

/**
 * A336402 Squares visited by a chess queen moving on a square-spiral numbered board where the queen moves to the closest unvisited square containing a prime number. In case of a tie it chooses the square with the smallest prime number.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A336402 extends FiniteSequence {

  protected A336402(final Lattice board) {
    super(1, FINITE, new int[0]);
    final Fast prime = new Fast();
    final BitSet seen = new BitSet();
    long point = board.origin();
    int current = 1;
    while (current != Integer.MAX_VALUE) {
      seen.set(current);
      add(Z.valueOf(current));
      final long start = point;
      final long[] rays = new long[board.neighbourCount(start)];
      int open = rays.length;
      int best = Integer.MAX_VALUE;
      current = Integer.MAX_VALUE;
      // Search all unblocked directions out to the best squared distance.
      for (int d = 1; open > 0 && d * d <= best; ++d) {
        for (int k = 0; k < rays.length; ++k) {
          if (d == 1 || rays[k] != start) {
            final long next = board.neighbour(d == 1 ? start : rays[k], k);
            final int n = GreedySpiralWalk.number(board, next);
            if (seen.get(n) || prime.isPrime(n)) {
              --open;
              rays[k] = start;
              final long dx = board.ordinate(next, 0) - board.ordinate(start, 0);
              final long dy = board.ordinate(next, 1) - board.ordinate(start, 1);
              final int dist = Math.toIntExact(dx * dx + dy * dy);
              if (!seen.get(n) && (dist < best || (dist == best && n < current))) {
                best = dist;
                current = n;
                point = next;
              }
            } else {
              rays[k] = next;
            }
          }
        }
      }
    }
  }

  /** Construct the sequence. */
  public A336402() {
    this(Lattices.Z2Q);
  }
}
