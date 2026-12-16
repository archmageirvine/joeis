package irvine.oeis.a236;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A236545 Number of partitions of n for which (number of occurrences of the least part) &lt; (number of occurrences of greatest part).
 * @author Gregory Morse
 */
public class A236545 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A236545() {
    super(1, false, p -> PartitionUtils.minCount(p) < PartitionUtils.maxCount(p));
  }
}
