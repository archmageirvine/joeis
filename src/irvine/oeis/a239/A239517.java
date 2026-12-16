package irvine.oeis.a239;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A239517 Number of partitions of n that are separable by the greatest part; see Comments.
 * @author Gregory Morse
 */
public class A239517 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A239517() {
    super(1, false, p -> p.length > 1 && Math.abs(2L * PartitionUtils.maxCount(p) - p.length) <= 1);
  }
}
