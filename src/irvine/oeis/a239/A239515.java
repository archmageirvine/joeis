package irvine.oeis.a239;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A239515 Number of partitions of n that are separable by the least part; see Comments.
 * @author Gregory Morse
 */
public class A239515 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A239515() {
    super(1, false, p -> p.length > 1 && Math.abs(2L * PartitionUtils.minCount(p) - p.length) <= 1);
  }
}
