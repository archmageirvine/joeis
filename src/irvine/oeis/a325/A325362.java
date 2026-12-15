package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325362
 * @author Gregory Morse
 */
public class A325362 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325362() {
    super(true, p -> ordered(differences(p, true), true, false));
  }
}
