package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363221 Number of strict integer partitions of n such that (length) * (maximum) &lt;= 2n.
 * @author Gregory Morse
 */
public class A363221 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363221() {
    super(1, false, p -> strict(p) && (long) p.length * p[0] <= 2 * sum(p));
  }
}
