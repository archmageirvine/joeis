package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325456 Heinz numbers of integer partitions with strictly increasing differences.
 * @author Gregory Morse
 */
public class A325456 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325456() {
    super(true, p -> ordered(differences(p, false), true, true));
  }
}
