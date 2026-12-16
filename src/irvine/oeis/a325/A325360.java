package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325360 Heinz numbers of integer partitions whose differences are weakly increasing.
 * @author Gregory Morse
 */
public class A325360 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325360() {
    super(true, p -> ordered(differences(p, false), true, false));
  }
}
