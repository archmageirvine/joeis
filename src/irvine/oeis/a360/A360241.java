package irvine.oeis.a360;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A360241 Number of integer partitions of n whose distinct parts have integer mean.
 * @author Gregory Morse
 */
public class A360241 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A360241() {
    super(0, false, p -> sum(distinct(p)) % PartitionUtils.distinctCount(p) == 0);
  }
}
