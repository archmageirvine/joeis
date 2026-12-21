package irvine.oeis;

import java.util.Arrays;
import java.util.function.Predicate;

import irvine.math.q.Q;

/**
 * Filter MM-numbers by the multiset of their parts, each in decreasing order.
 * @author Gregory Morse
 */
public class MultisetPartitionNumbers extends HeinzPartitionSequence {

  /**
   * Construct the sequence, including the empty system.
   * @param accept condition on the decoded parts
   */
  protected MultisetPartitionNumbers(final Predicate<int[][]> accept) {
    super(true, p -> accept.test(Arrays.stream(p).mapToObj(HeinzPartitionSequence::partition).toArray(int[][]::new)));
  }

  /** Positive means are distinct from the marker for an empty part. */
  protected static Q mean(final int[] p) {
    return p.length == 0 ? Q.ZERO : new Q(sum(p), p.length);
  }

  /** Test for a consecutive interval, optionally with repetitions. */
  protected static boolean interval(final int[] p, final boolean initial, final boolean strict) {
    for (int k = 1; k < p.length; ++k) {
      final int gap = p[k - 1] - p[k];
      if (gap > 1 || (strict && gap == 0)) {
        return false;
      }
    }
    return !initial || p.length == 0 || p[p.length - 1] == 1;
  }
}
