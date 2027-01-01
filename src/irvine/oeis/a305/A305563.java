package irvine.oeis.a305;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A305563 Number of reducible integer partitions of n.
 * @author Gregory Morse
 */
public class A305563 extends PartitionStatisticsSequence {

  /**
   * Sort multiplicities into decreasing partition order.
   * @param counts run lengths
   */
  public static void sortCounts(final int[] counts) {
    Arrays.sort(counts);
    for (int i = 0, j = counts.length - 1; i < j; ++i, --j) {
      final int tmp = counts[i];
      counts[i] = counts[j];
      counts[j] = tmp;
    }
  }

  private static boolean reducible(final int[] p) {
    if (p.length == 1) {
      return true;
    }
    if (Functions.GCD.i(p) != 1) {
      return false;
    }
    final int[] counts = runs(p);
    sortCounts(counts);
    return reducible(counts);
  }

  /** Construct the sequence. */
  public A305563() {
    super(1, false, A305563::reducible);
  }
}
