package irvine.oeis.a360;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A360455 Number of integer partitions of n for which the distinct parts have the same median as the multiplicities.
 * @author Gregory Morse
 */
public class A360455 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A360455() {
    super(0, true, p -> median2(distinct(p)) == runMedian2(p));
  }
}
