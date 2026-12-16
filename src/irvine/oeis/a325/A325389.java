package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325389 Heinz numbers of integer partitions whose augmented differences are weakly decreasing.
 * @author Gregory Morse
 */
public class A325389 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325389() {
    super(true, p -> ordered(augmented(p), false, false));
  }
}
