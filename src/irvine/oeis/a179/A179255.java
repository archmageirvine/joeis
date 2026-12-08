package irvine.oeis.a179;

import irvine.oeis.PartitionGapSequence;

/**
 * A179255 Number of partitions of n into distinct parts such that the successive differences of consecutive parts are nondecreasing.
 * are nondecreasing.
 * @author Gregory Morse
 */
public class A179255 extends PartitionGapSequence {

  /** Construct the sequence. */
  public A179255() {
    super(Gaps.INCREASING);
  }
}
