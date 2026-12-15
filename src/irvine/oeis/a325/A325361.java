package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325361
 * @author Gregory Morse
 */
public class A325361 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325361() {
    super(true, p -> ordered(differences(p, false), false, false));
  }
}
