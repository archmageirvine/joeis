package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325364 Heinz numbers of integer partitions whose differences (with the last part taken to be zero) are weakly decreasing.
 * @author Gregory Morse
 */
public class A325364 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325364() {
    super(true, p -> ordered(differences(p, true), false, false));
  }
}
