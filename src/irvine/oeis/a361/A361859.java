package irvine.oeis.a361;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A361859 Number of integer partitions of n such that the maximum is greater than or equal to twice the median.
 * @author Gregory Morse
 */
public class A361859 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A361859() {
    super(1, false, p -> p[0] >= median2(p));
  }
}
