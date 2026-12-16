package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325396 Heinz numbers of integer partitions whose augmented differences are strictly decreasing.
 * @author Gregory Morse
 */
public class A325396 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325396() {
    super(true, p -> ordered(augmented(p), false, true));
  }
}
