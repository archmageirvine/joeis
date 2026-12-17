package irvine.oeis.a325;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A325228 Number of integer partitions of n such that the lesser of the maximum part and the number of parts is 3.
 * @author Gregory Morse
 */
public class A325228 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A325228() {
    super(1, false, p -> Math.min(p.length, p[0]) == 3);
  }
}
