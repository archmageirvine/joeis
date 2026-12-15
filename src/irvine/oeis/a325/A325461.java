package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325461
 * @author Gregory Morse
 */
public class A325461 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325461() {
    super(true, p -> ordered(differences(p, true), false, true));
  }
}
