package irvine.oeis.a320;

import irvine.oeis.PartitionGapSequence;

/**
 * A320510 Number of partitions of n such that the successive differences of consecutive parts are decreasing, and first difference &lt; first part.
 * @author Gregory Morse
 */
public class A320510 extends PartitionGapSequence {

  /** Construct the sequence. */
  public A320510() {
    super(Order.INCREASING, true);
  }
}
