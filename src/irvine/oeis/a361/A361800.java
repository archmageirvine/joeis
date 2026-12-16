package irvine.oeis.a361;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A361800 Number of integer partitions of n with the same length as median.
 * @author Gregory Morse
 */
public class A361800 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A361800() {
    super(1, false, p -> 2L * p.length == median2(p));
  }
}
