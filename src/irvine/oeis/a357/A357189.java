package irvine.oeis.a357;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A357189 Number of integer partitions of n with the same length as alternating sum.
 * @author Gregory Morse
 */
public class A357189 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A357189() {
    super(0, true, p -> alternating(p) == p.length);
  }
}
