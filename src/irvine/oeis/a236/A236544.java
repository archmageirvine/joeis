package irvine.oeis.a236;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A236544
 * @author Gregory Morse
 */
public class A236544 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A236544() {
    super(1, false, p -> PartitionUtils.minCount(p) > PartitionUtils.maxCount(p));
  }
}
