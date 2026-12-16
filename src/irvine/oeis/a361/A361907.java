package irvine.oeis.a361;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A361907 Number of integer partitions of n such that (length) * (maximum) &gt; 2*n.
 * @author Gregory Morse
 */
public class A361907 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A361907() {
    super(1, false, p -> (long) p.length * p[0] > 2 * sum(p));
  }
}
