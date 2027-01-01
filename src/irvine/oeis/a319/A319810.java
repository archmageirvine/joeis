package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.oeis.PartitionStatisticsSequence;
import irvine.oeis.a305.A305563;

/**
 * A319810 Number of fully periodic integer partitions of n.
 * @author Gregory Morse
 */
public class A319810 extends PartitionStatisticsSequence {

  private static boolean fullyPeriodic(final int[] p) {
    if (p.length == 1) {
      return true;
    }
    final int[] counts = runs(p);
    if (Functions.GCD.i(counts) == 1) {
      return false;
    }
    A305563.sortCounts(counts);
    return fullyPeriodic(counts);
  }

  /** Construct the sequence. */
  public A319810() {
    super(1, false, A319810::fullyPeriodic);
  }
}
