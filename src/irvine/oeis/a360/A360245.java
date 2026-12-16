package irvine.oeis.a360;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A360245 Number of integer partitions of n where the parts have the same median as the distinct parts.
 * @author Gregory Morse
 */
public class A360245 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A360245() {
    super(0, true, p -> median2(p) == median2(distinct(p)));
  }
}
