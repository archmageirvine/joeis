package irvine.oeis.a361;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A361852 Number of integer partitions of n such that (length) * (maximum) &lt; 2n.
 * @author Gregory Morse
 */
public class A361852 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A361852() {
    super(1, false, p -> (long) p.length * p[0] < 2 * sum(p));
  }
}
