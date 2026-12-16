package irvine.oeis.a360;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A360690 Number of integer partitions of n with non-integer median of multiplicities.
 * @author Gregory Morse
 */
public class A360690 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A360690() {
    super(1, false, p -> (runMedian2(p) & 1) != 0);
  }
}
