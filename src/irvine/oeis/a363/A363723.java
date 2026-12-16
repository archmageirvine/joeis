package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363723 Number of integer partitions of n having a unique mode equal to the mean, i.e., partitions whose mean appears more times than each of the other parts.
 * @author Gregory Morse
 */
public class A363723 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363723() {
    super(0, false, p -> sum(p) == (long) mode(p) * p.length);
  }
}
