package irvine.oeis.a344;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A344608 Number of integer partitions of n with reverse-alternating sum &lt; 0.
 * @author Gregory Morse
 */
public class A344608 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A344608() {
    super(0, false, p -> (p.length & 1) == 0 && alternating(p) != 0);
  }
}
