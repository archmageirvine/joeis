package irvine.oeis.a382;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A382526 Number of integer partitions of n with fewer ones than greatest multiplicity.
 * @author Gregory Morse
 */
public class A382526 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A382526() {
    super(0, false, p -> PartitionUtils.count(p, 1) < multiplicity(p, true));
  }
}
