package irvine.oeis.a307;

import java.util.BitSet;

import irvine.math.lattice.Lattice;
import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A307344 Cells visited by a single pawn move for an even cell and a double pawn move for an odd cell on a numbered 3D grid and moving to the lowest available unvisited cell of different parity at each step.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A307344 extends FiniteSequence {

  private static int label(final long x, final long y, final long z, final boolean cube) {
    final long n = x + y + z;
    if (!cube) {
      return Math.toIntExact(n * (n + 1) / 2 + x + 1);
    }
    return Math.toIntExact(n * (n + 1) * (n + 2) / 6 + x * (2 * n - x + 3) / 2 + y + 1);
  }

  protected A307344(final boolean cube) {
    super(1, FINITE, new int[0]);
    final Lattice board = cube ? Lattices.Z3 : Lattices.Z2;
    final BitSet seen = new BitSet();
    long point = board.origin();
    int current = 1;
    while (current != Integer.MAX_VALUE) {
      seen.set(current);
      add(Z.valueOf(current));
      final long start = point;
      final int parity = current & 1;
      current = Integer.MAX_VALUE;
      for (int k = 0; k < board.neighbourCount(start); ++k) {
        final long step = board.neighbour(start, k);
        final long next = parity == 0 ? step : board.neighbour(step, k);
        final long x = board.ordinate(next, 0);
        final long y = board.ordinate(next, 1);
        final long z = cube ? board.ordinate(next, 2) : 0;
        if (x >= 0 && y >= 0 && z >= 0) {
          final int n = label(x, y, z, cube);
          if (n < current && (n & 1) != parity && !seen.get(n)) {
            current = n;
            point = next;
          }
        }
      }
    }
  }

  /** Construct the sequence. */
  public A307344() {
    this(true);
  }
}
