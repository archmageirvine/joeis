package irvine.oeis.a320;

import irvine.oeis.PartitionGapSequence;

/**
 * A320466 Number of partitions of n such that the successive differences of consecutive parts are nonincreasing.
 * @author Gregory Morse
 */
public class A320466 extends PartitionGapSequence {

  /** Construct the sequence. */
  public A320466() {
    super(Order.NONDECREASING, false);
  }
}
