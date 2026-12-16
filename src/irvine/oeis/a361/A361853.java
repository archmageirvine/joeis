package irvine.oeis.a361;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A361853 Number of integer partitions of n such that (length) * (maximum) = 2n.
 * @author Gregory Morse
 */
public class A361853 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A361853() {
    super(1, false, p -> (long) p.length * p[0] == 2 * sum(p));
  }
}
