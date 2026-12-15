package irvine.oeis.a360;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A360689
 * @author Gregory Morse
 */
public class A360689 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A360689() {
    super(1, false, p -> (median2(distinct(p)) & 1) != 0);
  }
}
