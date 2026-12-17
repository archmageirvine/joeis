package irvine.oeis;

import java.util.Arrays;
import java.util.function.Predicate;

import irvine.math.partition.PartitionUtils;

/**
 * Statistics of the multiset of part multiplicities.
 * @author Gregory Morse
 */
public class PartMultiplicityStatistics extends PartitionStatisticsSequence {

  /**
   * Construct the sequence.
   * @param offset first index
   * @param empty count the empty partition
   * @param predicate test on nonempty partitions
   */
  protected PartMultiplicityStatistics(final int offset, final boolean empty, final Predicate<int[]> predicate) {
    super(offset, empty, predicate);
  }

  /** Multiplicities in decreasing partition order. */
  protected static int[] sortedRuns(final int[] p) {
    final int[] r = runs(p);
    Arrays.sort(r);
    for (int i = 0, j = r.length - 1; i < j; ++i, --j) {
      final int t = r[i];
      r[i] = r[j];
      r[j] = t;
    }
    return r;
  }

  /** Whether the values cover an initial interval of positive integers. */
  protected static boolean initial(final int[] p) {
    return p[0] == PartitionUtils.distinctCount(p);
  }

  /** Whether the partition contains the multiset of its multiplicities. */
  protected static boolean containsRuns(final int[] p) {
    final int[] r = sortedRuns(p);
    int i = 0;
    for (final int v : p) {
      if (v == r[i]) {
        if (++i == r.length) {
          return true;
        }
      }
    }
    return false;
  }

  /** Number of distinct parts having the least or greatest multiplicity. */
  protected static int extremes(final int[] p, final boolean greatest) {
    final int[] r = runs(p);
    int best = r[0];
    int count = 0;
    for (final int v : r) {
      if (greatest ? v > best : v < best) {
        best = v;
        count = 0;
      }
      if (v == best) {
        ++count;
      }
    }
    return count;
  }

  /** Whether a part other than the two extremes has odd multiplicity. */
  protected static boolean oddInterior(final int[] p) {
    final int[] r = runs(p);
    for (int j = 1; j < r.length - 1; ++j) {
      if ((r[j] & 1) != 0) {
        return true;
      }
    }
    return false;
  }
}
