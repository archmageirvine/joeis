package irvine.oeis.a344;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A344607 Number of integer partitions of n with reverse-alternating sum &gt;= 0.
 * @author Gregory Morse
 */
public class A344607 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A344607() {
    super(0, true, p -> (p.length & 1) != 0 || alternating(p) == 0);
  }
}
