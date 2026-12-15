package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325460
 * @author Gregory Morse
 */
public class A325460 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325460() {
    super(true, p -> ordered(differences(p, true), true, true));
  }
}
