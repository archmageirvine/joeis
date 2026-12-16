package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325361 Heinz numbers of integer partitions whose differences are weakly decreasing.
 * @author Gregory Morse
 */
public class A325361 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325361() {
    super(true, p -> ordered(differences(p, false), false, false));
  }
}
