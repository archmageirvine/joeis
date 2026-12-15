package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325396
 * @author Gregory Morse
 */
public class A325396 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325396() {
    super(true, p -> ordered(augmented(p), false, true));
  }
}
