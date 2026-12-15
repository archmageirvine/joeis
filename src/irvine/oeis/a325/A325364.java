package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325364
 * @author Gregory Morse
 */
public class A325364 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325364() {
    super(true, p -> ordered(differences(p, true), false, false));
  }
}
