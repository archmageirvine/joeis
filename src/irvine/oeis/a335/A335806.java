package irvine.oeis.a335;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A335806 The number of n-step self avoiding walks on a 3D cubic lattice confined inside a box of size 2x2x2 where the walk starts at the middle of the box's edge.
 * @author Georg Fischer, Gregory Morse
 */
public class A335806 extends FiniteSequence {

  private static void search(final int[] adjacent, final long[] counts, final int vertex, final int used, final int steps) {
    ++counts[steps];
    for (int moves = adjacent[vertex] & ~used; moves != 0; moves &= moves - 1) {
      search(adjacent, counts, Integer.numberOfTrailingZeros(moves), used | (moves & -moves), steps + 1);
    }
  }

  /**
   * Construct the sequence.
   * @param start starting vertex encoded as x + 3y + 9z
   */
  protected A335806(final int start) {
    super(0, FINITE, new Z[0]);
    final int[] adjacent = new int[27];
    for (int v = 0; v < adjacent.length; ++v) {
      for (int step = 1; step <= 9; step *= 3) {
        if (v / step % 3 < 2) {
          adjacent[v] |= 1 << (v + step);
          adjacent[v + step] |= 1 << v;
        }
      }
    }
    final long[] counts = new long[27];
    search(adjacent, counts, start, 1 << start, 0);
    for (final long c : counts) {
      add(Z.valueOf(c));
      if (c == 0) {
        return;
      }
    }
    add(Z.ZERO);
  }

  /** Construct the sequence. */
  public A335806() {
    this(1);
  }
}
