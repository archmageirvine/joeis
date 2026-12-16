package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363724 Number of integer partitions of n whose mean is a mode, i.e., partitions whose mean appears at least as many times as each of the other parts.
 * @author Gregory Morse
 */
public class A363724 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363724() {
    super(1, false, p -> modalMean(p));
  }
}
