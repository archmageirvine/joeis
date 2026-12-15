package irvine.oeis.a236;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A236543
 * @author Gregory Morse
 */
public class A236543 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A236543() {
    super(1, false, p -> PartitionUtils.minCount(p) == PartitionUtils.maxCount(p));
  }
}
