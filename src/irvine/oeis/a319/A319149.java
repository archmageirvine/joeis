package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.oeis.PartitionStatisticsSequence;
import irvine.oeis.a305.A305563;

/**
 * A319149 Number of superperiodic integer partitions of n.
 * @author Gregory Morse
 */
public class A319149 extends PartitionStatisticsSequence {

  private static boolean superperiodic(final int[] p) {
    if (p.length == 1 && p[0] == 1) {
      return true;
    }
    if (Functions.GCD.i(p) == 1) {
      return false;
    }
    final int[] counts = runs(p);
    A305563.sortCounts(counts);
    return superperiodic(counts);
  }

  /** Construct the sequence. */
  public A319149() {
    super(1, false, A319149::superperiodic);
  }
}
