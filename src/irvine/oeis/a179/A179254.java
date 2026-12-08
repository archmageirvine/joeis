package irvine.oeis.a179;

import irvine.oeis.PartitionGapSequence;

/**
 * A179254 Number of partitions of n into distinct parts such that the successive differences of consecutive parts are strictly increasing.
 * are strictly increasing.
 * @author Gregory Morse
 */
public class A179254 extends PartitionGapSequence {

  /** Construct the sequence. */
  public A179254() {
    super(Gaps.STRICTLY_INCREASING);
  }
}
