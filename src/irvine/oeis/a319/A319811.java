package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.oeis.PartitionStatisticsSequence;
import irvine.oeis.a305.A305563;

/**
 * A319811 Number of totally aperiodic integer partitions of n.
 * @author Gregory Morse
 */
public class A319811 extends PartitionStatisticsSequence {

  private static boolean totallyAperiodic(final int[] p) {
    final int[] counts = runs(p);
    if (counts.length == p.length) {
      return true;
    }
    if (Functions.GCD.i(counts) != 1) {
      return false;
    }
    A305563.sortCounts(counts);
    return totallyAperiodic(counts);
  }

  /** Construct the sequence. */
  public A319811() {
    super(1, false, A319811::totallyAperiodic);
  }
}
