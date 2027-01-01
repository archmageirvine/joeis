package irvine.oeis.a332;

import irvine.oeis.PartitionStatisticsSequence;
import irvine.oeis.a305.A305563;

/**
 * A332339 Number of alternately co-strong reversed integer partitions of n.
 * @author Gregory Morse
 */
public class A332339 extends PartitionStatisticsSequence {

  private static boolean test(final int[] p, final boolean reverse) {
    if (p.length == 1 && p[0] == 1) {
      return true;
    }
    final int[] counts = runs(p);
    for (int k = 1; k < counts.length; ++k) {
      if (reverse ? counts[k - 1] < counts[k] : counts[k - 1] > counts[k]) {
        return false;
      }
    }
    if (!reverse) {
      A305563.sortCounts(counts);
    }
    return test(counts, false);
  }

  /** Construct the sequence. */
  public A332339() {
    super(0, true, p -> test(p, true));
  }
}
