package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325460 Heinz numbers of integer partitions with strictly increasing differences (with the last part taken to be 0).
 * @author Gregory Morse
 */
public class A325460 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325460() {
    super(true, p -> ordered(differences(p, true), true, true));
  }
}
