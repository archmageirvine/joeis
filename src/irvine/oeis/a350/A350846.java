package irvine.oeis.a350;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A350846 Number of integer partitions of n with at least two adjacent parts of quotient 2.
 * @author Gregory Morse
 */
public class A350846 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A350846() {
    super(0, false, p -> {
      for (int i = 1; i < p.length; ++i) {
        if (p[i - 1] == 2L * p[i]) {
          return true;
        }
      }
      return false;
    });
  }
}
