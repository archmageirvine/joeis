package irvine.oeis.a179;

import irvine.oeis.PartitionGapSequence;

/**
 * A179080 Number of partitions of n into distinct parts where all differences between consecutive parts are odd.
 * @author Gregory Morse
 */
public class A179080 extends PartitionGapSequence {

  /** Construct the sequence. */
  public A179080() {
    super(Gaps.ODD);
  }
}
