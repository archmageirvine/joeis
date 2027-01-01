package irvine.oeis.a239;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A239946 Number of partitions of n not containing the number of distinct parts as a part.
 * @author Gregory Morse
 */
public class A239946 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A239946() {
    super(0, true, p -> !PartitionUtils.isPart(p, PartitionUtils.distinctCount(p)));
  }
}
