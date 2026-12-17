package irvine.oeis.a360;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A360251 Number of integer partitions of n where the parts have lesser mean than the distinct parts.
 * @author Gregory Morse
 */
public class A360251 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A360251() {
    super(0, false, p -> compareMeans(p) < 0);
  }
}
