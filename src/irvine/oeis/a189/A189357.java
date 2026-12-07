package irvine.oeis.a189;

import irvine.oeis.PartitionGapSequence;

/**
 * A189357 Number of partitions of n into distinct parts where all differences between consecutive parts are even.
 * @author Gregory Morse
 */
public class A189357 extends PartitionGapSequence {

  /** Construct the sequence. */
  public A189357() {
    super(Gaps.EVEN);
  }
}
