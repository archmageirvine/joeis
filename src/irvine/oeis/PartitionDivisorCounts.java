package irvine.oeis;

import java.util.function.Predicate;

/**
 * Conditions on the union of the divisor sets of the parts.
 * @author Gregory Morse
 */
public class PartitionDivisorCounts extends PartitionPredicateSequence {

  /**
   * Construct the sequence.
   * @param offset first index
   * @param empty include the empty partition
   * @param predicate test on nonempty partitions
   */
  protected PartitionDivisorCounts(final int offset, final boolean empty, final Predicate<int[]> predicate) {
    super(offset, empty, predicate);
  }

  /** Whether all divisors of each part are present. */
  public static boolean closed(final int[] p) {
    return PrimeIndexPredicateSequence.divisorClosed(p);
  }

  /** Number of distinct divisors of parts. */
  protected static int divisors(final int[] p) {
    final boolean[] seen = new boolean[p[0] + 1];
    int count = 0;
    int prev = 0;
    for (final int v : p) {
      if (v != prev) {
        for (int d = 1; d <= v / d; ++d) {
          if (v % d == 0) {
            if (!seen[d]) {
              seen[d] = true;
              ++count;
            }
            if (!seen[v / d]) {
              seen[v / d] = true;
              ++count;
            }
          }
        }
        prev = v;
      }
    }
    return count;
  }
}
