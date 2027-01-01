package irvine.oeis.a320;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A320226 Number of integer partitions of n whose non-1 parts are all equal.
 * @author Gregory Morse
 */
public class A320226 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A320226() {
    super(0, true, p -> PartitionUtils.gt1Count(p) <= 1);
  }
}
