package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325367 Heinz numbers of integer partitions with distinct differences between successive parts (with the last part taken to be zero).
 * @author Gregory Morse
 */
public class A325367 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325367() {
    super(true, p -> distinct(differences(p, true)));
  }
}
