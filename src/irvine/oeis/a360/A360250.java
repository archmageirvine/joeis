package irvine.oeis.a360;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A360250 Number of integer partitions of n where the parts have greater mean than the distinct parts.
 * @author Gregory Morse
 */
public class A360250 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A360250() {
    super(0, false, p -> compareMeans(p) > 0);
  }
}
