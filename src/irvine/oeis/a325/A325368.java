package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325368 Heinz numbers of integer partitions with distinct differences between successive parts.
 * @author Gregory Morse
 */
public class A325368 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325368() {
    super(true, p -> distinct(differences(p, false)));
  }
}
