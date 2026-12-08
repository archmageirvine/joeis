package irvine.oeis.a320;

import irvine.oeis.PartitionGapSequence;

/**
 * A320388 Number of partitions of n into distinct parts such that the successive differences of consecutive parts are decreasing.
 * are decreasing.
 * @author Gregory Morse
 */
public class A320388 extends PartitionGapSequence {

  /** Construct the sequence. */
  public A320388() {
    super(Gaps.STRICTLY_DECREASING);
  }
}
