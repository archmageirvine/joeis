package irvine.oeis.a360;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A360683 Number of integer partitions of n whose second differences sum to 0, meaning either there is only one part, or the first two parts have the same difference as the last two parts.
 * @author Gregory Morse
 */
public class A360683 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A360683() {
    super(0, true, p -> p.length == 1 || p[0] - p[1] == p[p.length - 2] - p[p.length - 1]);
  }
}
