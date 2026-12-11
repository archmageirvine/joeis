package irvine.oeis.a320;

import irvine.oeis.PartitionGapSequence;

/**
 * A320470 Number of partitions of n such that the successive differences of consecutive parts are strictly decreasing.
 * @author Gregory Morse
 */
public class A320470 extends PartitionGapSequence {

  /** Construct the sequence. */
  public A320470() {
    super(Order.INCREASING, false);
  }
}
