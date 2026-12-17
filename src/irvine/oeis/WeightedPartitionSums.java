package irvine.oeis;

import java.util.function.Predicate;

/**
 * Conditions on the one-based weighted sums of parts.
 * @author Gregory Morse
 */
public class WeightedPartitionSums extends PartitionStatisticsSequence {

  /**
   * Construct the sequence.
   * @param offset first index
   * @param empty include the empty partition
   * @param predicate test on nonempty partitions
   */
  protected WeightedPartitionSums(final int offset, final boolean empty, final Predicate<int[]> predicate) {
    super(offset, empty, predicate);
  }

  /** Sum of each part times its one-based position. */
  protected static long weighted(final int[] p) {
    long sum = 0;
    for (int k = 0; k < p.length; ++k) {
      sum += (k + 1L) * p[k];
    }
    return sum;
  }
}
