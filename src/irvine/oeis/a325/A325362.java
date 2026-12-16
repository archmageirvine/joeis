package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325362 Heinz numbers of integer partitions whose differences (with the last part taken to be 0) are weakly increasing.
 * @author Gregory Morse
 */
public class A325362 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325362() {
    super(true, p -> ordered(differences(p, true), true, false));
  }
}
