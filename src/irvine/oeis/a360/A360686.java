package irvine.oeis.a360;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A360686 Number of integer partitions of n whose distinct parts have integer median.
 * @author Gregory Morse
 */
public class A360686 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A360686() {
    super(1, false, p -> (median2(distinct(p)) & 1) == 0);
  }
}
