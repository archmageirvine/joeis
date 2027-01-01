package irvine.oeis.a364;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A364793 Number of partitions of n with at most four part sizes.
 * @author Gregory Morse
 */
public class A364793 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A364793() {
    super(0, true, p -> PartitionUtils.distinctCount(p) <= 4);
  }
}
