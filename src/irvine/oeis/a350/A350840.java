package irvine.oeis.a350;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A350840 Number of strict integer partitions of n with no adjacent parts of quotient 2.
 * @author Gregory Morse
 */
public class A350840 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A350840() {
    super(0, true, p -> {
      for (int k = 1; k < p.length; ++k) {
        if (p[k - 1] == p[k] || p[k - 1] == 2L * p[k]) {
          return false;
        }
      }
      return true;
    });
  }
}
