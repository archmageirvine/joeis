package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A324942 Number of cyclic change-ringing sequences of length n for 4 bells.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A324942 extends FiniteSequence {

  private static boolean adjacent(final int[] a, final int[] b) {
    // Each permutation lists the positions of the four bells.
    for (int k = 0; k < a.length; ++k) {
      if (Math.abs(a[k] - b[k]) > 1) {
        return false;
      }
    }
    return true;
  }

  private static void search(final int[] edges, final int[] counts, final boolean cyclic, final int vertex, final int used) {
    if (!cyclic || (edges[vertex] & 1) != 0) {
      ++counts[Integer.bitCount(used) - 1];
    }
    for (int mask = edges[vertex] & ~used; mask != 0; mask &= mask - 1) {
      search(edges, counts, cyclic, Integer.numberOfTrailingZeros(mask), used | Integer.lowestOneBit(mask));
    }
  }

  protected A324942(final boolean cyclic) {
    super(1, FINITE, new int[0]);
    final Permutation perm = new Permutation(4);
    final int[][] rows = new int[24][];
    final int[] edges = new int[rows.length];
    for (int k = 0; k < rows.length; ++k) {
      rows[k] = perm.next().clone();
      for (int j = 0; j <= k; ++j) {
        if (adjacent(rows[j], rows[k])) {
          edges[j] |= 1 << k;
          edges[k] |= 1 << j;
        }
      }
    }
    final int[] counts = new int[rows.length];
    search(edges, counts, cyclic, 0, 1);
    for (final int count : counts) {
      add(Z.valueOf(count));
    }
  }

  /** Construct the sequence. */
  public A324942() {
    this(true);
  }
}
