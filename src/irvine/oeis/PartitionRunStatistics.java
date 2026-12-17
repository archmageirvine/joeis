package irvine.oeis;

import java.util.Arrays;
import java.util.function.IntPredicate;
import java.util.function.Predicate;

import irvine.math.partition.PartitionUtils;

/**
 * Conditions on the lengths and sums of runs of parts.
 * @author Gregory Morse
 */
public class PartitionRunStatistics extends PartitionStatisticsSequence {

  /**
   * Construct the sequence.
   * @param offset first index
   * @param empty count the empty partition
   * @param predicate test on nonempty partitions
   */
  protected PartitionRunStatistics(final int offset, final boolean empty, final Predicate<int[]> predicate) {
    super(offset, empty, predicate);
  }

  /** Whether the run lengths increase then decrease, or vice versa. */
  protected static boolean unimodal(final int[] p, final boolean valley) {
    final int[] r = runs(p);
    boolean turned = false;
    for (int k = 1; k < r.length; ++k) {
      if (r[k] != r[k - 1]) {
        if ((r[k] < r[k - 1]) != valley) {
          turned = true;
        } else if (turned) {
          return false;
        }
      }
    }
    return true;
  }

  /** Monotone run lengths in either direction. */
  protected static boolean monotone(final int[] p, final boolean strict) {
    final int[] r = runs(p);
    return HeinzPartitionSequence.ordered(r, true, strict) || HeinzPartitionSequence.ordered(r, false, strict);
  }

  /** Whether the parts cover an initial interval. */
  protected static boolean initial(final int[] p) {
    return p[0] == PartitionUtils.distinctCount(p);
  }

  /** Sums of constant runs, starting with the smallest part. */
  protected static int[] sums(final int[] p) {
    return PrimeIndexPredicateSequence.runSums(p);
  }

  /** Whether the runs defined by allowed gaps have equal or distinct lengths. */
  protected static boolean lengths(final int[] p, final IntPredicate allowed, final boolean equal) {
    final boolean[] seen = new boolean[p.length + 1];
    for (int i = 0; i < p.length; ) {
      final int start = i++;
      while (i < p.length && allowed.test(p[i - 1] - p[i])) {
        ++i;
      }
      final int length = i - start;
      if (start != 0 && seen[length] != equal) {
        return false;
      }
      seen[length] = true;
    }
    return true;
  }

  /** Whether repeated condensation ends at a singleton. */
  protected static boolean singleton(final int[] p) {
    int[] parts = p;
    while (parts.length > 1) {
      final int[] next = sums(parts);
      if (next.length == parts.length) {
        return false;
      }
      Arrays.sort(next);
      for (int i = 0, j = next.length - 1; i < j; ++i, --j) {
        final int t = next[i];
        next[i] = next[j];
        next[j] = t;
      }
      parts = next;
    }
    return true;
  }
}
