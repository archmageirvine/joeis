package irvine.oeis.a361;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A361857 Number of integer partitions of n such that the maximum is greater than twice the median.
 * @author Gregory Morse
 */
public class A361857 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A361857() {
    super(1, false, p -> p[0] > median2(p));
  }
}
