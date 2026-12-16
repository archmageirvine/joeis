package irvine.oeis.a360;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A360687 Number of integer partitions of n whose multiplicities have integer median.
 * @author Gregory Morse
 */
public class A360687 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A360687() {
    super(1, false, p -> (runMedian2(p) & 1) == 0);
  }
}
