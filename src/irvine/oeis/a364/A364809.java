package irvine.oeis.a364;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A364809 Number of partitions of n with at most five part sizes.
 * @author Gregory Morse
 */
public class A364809 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A364809() {
    super(0, true, p -> PartitionUtils.distinctCount(p) <= 5);
  }
}
