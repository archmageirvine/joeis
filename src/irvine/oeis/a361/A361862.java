package irvine.oeis.a361;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A361862 Number of integer partitions of n such that (maximum) - (minimum) = (mean).
 * @author Gregory Morse
 */
public class A361862 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A361862() {
    super(1, false, p -> (long) (p[0] - PartitionUtils.min(p)) * p.length == sum(p));
  }
}
