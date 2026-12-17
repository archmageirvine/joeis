package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363532 Number of integer partitions of n with weighted alternating sum 0.
 * @author Gregory Morse
 */
public class A363532 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363532() {
    super(0, true, p -> {
      long sum = 0;
      for (int k = 0; k < p.length; ++k) {
        sum += ((k & 1) == 0 ? k + 1L : -1L - k) * p[k];
      }
      return sum == 0;
    });
  }
}
