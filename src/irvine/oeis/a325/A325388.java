package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325388 Heinz numbers of strict integer partitions with distinct differences (with the last part taken to be 0).
 * @author Gregory Morse
 */
public class A325388 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325388() {
    super(true, p -> distinct(p) && distinct(differences(p, true)));
  }
}
