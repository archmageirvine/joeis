package irvine.oeis;

import java.util.Arrays;
import java.util.function.ToLongFunction;

import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Statistics of the multiset of prime indices in decreasing order.
 * @author Gregory Morse
 */
public class PrimeIndexStatistics extends HeinzWords {

  /**
   * Construct the sequence, omitting the empty multiset when starting at 2.
   * @param offset first integer, 1 or 2
   * @param statistic function on the multiset
   */
  protected PrimeIndexStatistics(final int offset, final ToLongFunction<int[]> statistic) {
    super(offset, p -> offset == 2 && p.length == 0 ? new Z[0] : new Z[] {Z.valueOf(statistic.applyAsLong(p))});
  }

  /** Mean of a nonempty multiset. */
  public static Q mean(final int[] p) {
    return new Q(PartitionStatisticsSequence.sum(p), p.length);
  }

  /** Number of fixed points in increasing order. */
  public static int fixedPoints(final int[] p) {
    int count = 0;
    for (int k = 0; k < p.length; ++k) {
      if (p[k] == p.length - k) {
        ++count;
      }
    }
    return count;
  }

  /** Twice the median of a sorted multiset. */
  public static long median2(final int[] p) {
    return PartitionStatisticsSequence.median2(p);
  }

  /** Twice the median of the differences in increasing order with zero prepended. */
  public static long gapMedian2(final int[] p) {
    final int[] gaps = PrimeIndexRows.differences(PrimeIndexRows.reverse(p), true);
    Arrays.sort(gaps);
    return median2(gaps);
  }

  /** Select the smallest or largest part of greatest or least multiplicity. */
  protected static int extreme(final int[] p, final boolean high, final boolean frequent) {
    int best = frequent ? 0 : Integer.MAX_VALUE;
    int value = 0;
    for (int i = 0; i < p.length; ) {
      final int start = i++;
      while (i < p.length && p[i] == p[start]) {
        ++i;
      }
      final int count = i - start;
      if ((frequent ? count > best : count < best) || (!high && count == best)) {
        best = count;
        value = p[start];
      }
    }
    return value;
  }
}
