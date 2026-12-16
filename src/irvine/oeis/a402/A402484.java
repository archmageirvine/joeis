package irvine.oeis.a402;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A402484 Number of partitions of n such that (greatest part) / (least part) = number of parts.
 * @author Gregory Morse
 */
public class A402484 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A402484() {
    super(1, false, p -> p[0] == (long) PartitionUtils.min(p) * p.length);
  }
}
