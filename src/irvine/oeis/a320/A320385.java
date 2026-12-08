package irvine.oeis.a320;

import irvine.oeis.PartitionGapSequence;

/**
 * A320385 Number of partitions of n into distinct parts such that the successive differences of consecutive parts are decreasing, and first difference &lt; first part.
 * are decreasing, and first difference &lt; first part.
 * @author Gregory Morse
 */
public class A320385 extends PartitionGapSequence {

  /** Construct the sequence. */
  public A320385() {
    super(Gaps.DECREASING_BELOW_FIRST);
  }
}
