package irvine.oeis.a360;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A360244 Number of integer partitions of n where the parts do not have the same median as the distinct parts.
 * @author Gregory Morse
 */
public class A360244 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A360244() {
    super(0, false, p -> median2(p) != median2(distinct(p)));
  }
}
