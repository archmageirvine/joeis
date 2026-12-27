package irvine.oeis.a273;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A273000 The E_6-Eulerian numbers.
 * @author Georg Fischer, Gregory Morse
 */
public class A273000 extends FiniteSequence {

  // Coordinates in the fundamental weight basis. Store a + b*phi in
  // adjacent slots, where phi^2 = phi + 1 for the edge labeled 5 in H.
  private static int[] reflect(final char type, final int rank, final int[] v, final int i) {
    final int[] w = v.clone();
    final int a = v[2 * i];
    final int b = v[2 * i + 1];
    w[2 * i] = -a;
    w[2 * i + 1] = -b;
    for (int j = 0; j < rank; ++j) {
      final int u = Math.min(i, j);
      final int t = Math.max(i, j);
      // Type E has a fork; F and H are paths.
      if (type == 'E' && t == rank - 1 ? u == rank - 4 : t == u + 1) {
        if (type == 'H' && u == 0) {
          w[2 * j] += b;
          w[2 * j + 1] += a + b;
        } else {
          w[2 * j] += type == 'F' && i == 1 && j == 2 ? 2 * a : a;
          w[2 * j + 1] += b;
        }
      }
    }
    return w;
  }

  // Removing the first generator from a parabolic subgroup gives the
  // stabilizer of the corresponding fundamental weight.
  private static int index(final char type, final int rank, final int mask) {
    final TreeSet<int[]> seen = new TreeSet<>(Arrays::compare);
    final ArrayDeque<int[]> queue = new ArrayDeque<>();
    final int[] start = new int[2 * rank];
    start[2 * Integer.numberOfTrailingZeros(mask)] = 1;
    seen.add(start);
    queue.add(start);
    while (!queue.isEmpty()) {
      final int[] v = queue.remove();
      for (int m = mask; m != 0; m &= m - 1) {
        final int i = Integer.numberOfTrailingZeros(m);
        if (v[2 * i] != 0 || v[2 * i + 1] != 0) {
          final int[] w = reflect(type, rank, v, i);
          if (seen.add(w)) {
            queue.add(w);
          }
        }
      }
    }
    return seen.size();
  }

  A273000(final char type, final int rank) {
    super(0, FINITE, new Z[0]);
    final long[] order = new long[1 << rank];
    order[0] = 1;
    for (int m = 1; m < order.length; ++m) {
      order[m] = order[m & (m - 1)] * index(type, rank, m);
    }
    // Elements whose descents lie in S are the minimal representatives
    // modulo the complementary parabolic. Invert to count exact descent sets.
    final int all = order.length - 1;
    final long[] count = new long[rank + 1];
    final long[] exact = new long[order.length];
    for (int m = 0; m <= all; ++m) {
      exact[m] = order[all] / order[all ^ m];
      for (int s = m; s != 0; s = (s - 1) & m) {
        exact[m] -= exact[m ^ s];
      }
      count[Integer.bitCount(m)] += exact[m];
    }
    for (final long c : count) {
      add(Z.valueOf(c));
    }
  }

  /** Construct the sequence. */
  public A273000() {
    this('E', 6);
  }
}
