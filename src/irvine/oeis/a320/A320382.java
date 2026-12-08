package irvine.oeis.a320;

import irvine.oeis.PartitionGapSequence;

/**
 * A320382 Number of partitions of n into distinct parts such that the successive differences of consecutive parts are nonincreasing.
 * are nonincreasing.
 * @author Gregory Morse
 */
public class A320382 extends PartitionGapSequence {

  /** Construct the sequence. */
  public A320382() {
    super(Gaps.DECREASING);
  }
}
