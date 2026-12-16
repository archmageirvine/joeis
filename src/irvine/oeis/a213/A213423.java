package irvine.oeis.a213;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A213423 Number of partitions of n in which all parts are &gt;= 2 and the largest part occurs at least four times.
 * @author Gregory Morse
 */
public class A213423 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A213423() {
    super(8, false, p -> PartitionUtils.min(p) >= 2 && PartitionUtils.maxCount(p) >= 4);
  }
}
