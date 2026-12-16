package irvine.oeis.a361;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A361850 Number of strict integer partitions of n such that the maximum is twice the median.
 * @author Gregory Morse
 */
public class A361850 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A361850() {
    super(1, false, p -> strict(p) && p[0] == median2(p));
  }
}
