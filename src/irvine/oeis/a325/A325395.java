package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325395 Heinz numbers of integer partitions whose augmented differences are strictly increasing.
 * @author Gregory Morse
 */
public class A325395 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325395() {
    super(true, p -> ordered(augmented(p), true, true));
  }
}
