package irvine.oeis.a215;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A215605 Number of unordered interval sequences that sum up to 12n in Schoenberg 12-tone rows.
 * @author Georg Fischer, Gregory Morse
 */
public class A215605 extends FiniteSequence {

  private static void count(final int remaining, final int last, final int first, final int descents, final long key, final Set<Long> seen, final int[] counts) {
    if (remaining == 0) {
      if (seen == null) {
        ++counts[Long.bitCount(key | (1L << (12 - last)))];
      } else if (seen.add(key + (1L << (4 * (12 - last))))) {
        // Closing the cycle adds one more descent.
        ++counts[descents + 1];
      }
      return;
    }
    for (int mask = remaining; mask != 0; mask &= mask - 1) {
      final int k = Integer.numberOfTrailingZeros(mask);
      final int delta = k < last ? k + 12 - last : k - last;
      // Ordered rows only need the set of intervals; cyclic multisets need four bits per multiplicity.
      final long next = seen == null ? key | (1L << delta) : key + (1L << (4 * delta));
      // Rotate an unordered cycle to start with a least interval.
      if (seen == null || delta >= first) {
        count(remaining ^ (1 << k), k, last == 0 ? delta : first, descents + (k < last ? 1 : 0), next, seen, counts);
      }
    }
  }

  A215605(final boolean ordered) {
    super(1, FINITE, new Z[0]);
    final int[] counts = new int[12];
    count((1 << 12) - 2, 0, 0, 0, 0, ordered ? null : new HashSet<>(), counts);
    for (int k = 1; k < counts.length; ++k) {
      add(Z.valueOf(counts[k]));
    }
  }

  /** Construct the sequence. */
  public A215605() {
    this(false);
  }
}
