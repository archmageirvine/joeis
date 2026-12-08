package irvine.oeis.a179;

import irvine.oeis.PartitionGapSequence;

/**
 * A179269 Number of partitions of n into distinct parts such that the successive differences of consecutive parts are increasing, and first difference &gt; first part.
 * are increasing, and first difference &gt; first part.
 * @author Gregory Morse
 */
public class A179269 extends PartitionGapSequence {

  /** Construct the sequence. */
  public A179269() {
    super(Gaps.INCREASING_ABOVE_FIRST);
  }
}
