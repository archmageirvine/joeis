package irvine.oeis.a361;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A361861 Number of integer partitions of n where the median is twice the minimum.
 * @author Gregory Morse
 */
public class A361861 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A361861() {
    super(1, false, p -> median2(p) == 4L * PartitionUtils.min(p));
  }
}
