package irvine.oeis.a350;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A350842 Number of integer partitions of n with no difference -2.
 * @author Gregory Morse
 */
public class A350842 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A350842() {
    super(0, true, p -> {
      for (int i = 1; i < p.length; ++i) {
        if (p[i - 1] - p[i] == 2) {
          return false;
        }
      }
      return true;
    });
  }
}
