package irvine.oeis.a399;

import java.util.BitSet;

import irvine.factor.prime.Fast;
import irvine.math.lattice.Lattice;
import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.GreedySpiralWalk;

/**
 * A399612 Labels of successive landing squares of a rook on the Ulam spiral, starting at 2 and repeatedly moving to the smallest prime reachable without revisiting or passing over an earlier landing square.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A399612 extends FiniteSequence {

  /** Construct the sequence. */
  public A399612() {
    super(1, FINITE, new int[0]);
    final Lattice board = Lattices.Z2;
    final BitSet seen = new BitSet();
    final Fast prime = new Fast();
    long point = board.toPoint(1, 0);
    int current = 2;
    while (current != Integer.MAX_VALUE) {
      seen.set(current);
      add(Z.valueOf(current));
      final long[] rays = {point, point, point, point};
      current = Integer.MAX_VALUE;
      int blocked = 0;
      while (blocked != 15) {
        for (int k = 0; k < rays.length; ++k) {
          if ((blocked & (1 << k)) == 0) {
            final long prev = rays[k];
            rays[k] = board.neighbour(prev, k);
            final int label = GreedySpiralWalk.number(board, rays[k]);
            // Past a corner labels only increase on an outward ray.
            // On the last open ray (-11,-r), r >= 11, the label is (4r-5)(r+2).
            if (seen.get(label) || (label >= current && label > GreedySpiralWalk.number(board, prev))
              || (board.ordinate(rays[k], 0) == -11 && board.ordinate(rays[k], 1) <= -11 && board.ordinate(rays[k], 1) < board.ordinate(prev, 1))) {
              blocked |= 1 << k;
            } else if (label < current && prime.isPrime(label)) {
              current = label;
              point = rays[k];
            }
          }
        }
      }
    }
  }
}
