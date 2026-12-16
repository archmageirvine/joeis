package irvine.oeis.a360;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A360243 Number of integer partitions of n where the parts have the same mean as the distinct parts.
 * @author Gregory Morse
 */
public class A360243 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A360243() {
    super(0, true, p -> compareMeans(p) == 0);
  }
}
