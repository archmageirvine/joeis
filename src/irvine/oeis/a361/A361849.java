package irvine.oeis.a361;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A361849 Number of integer partitions of n such that the maximum is twice the median.
 * @author Gregory Morse
 */
public class A361849 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A361849() {
    super(1, false, p -> p[0] == median2(p));
  }
}
