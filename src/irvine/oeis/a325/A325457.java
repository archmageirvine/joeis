package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325457
 * @author Gregory Morse
 */
public class A325457 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325457() {
    super(true, p -> ordered(differences(p, false), false, true));
  }
}
