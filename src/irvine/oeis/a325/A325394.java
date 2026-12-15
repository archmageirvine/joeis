package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325394
 * @author Gregory Morse
 */
public class A325394 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325394() {
    super(true, p -> ordered(augmented(p), true, false));
  }
}
