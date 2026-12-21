package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325777 Heinz numbers of integer partitions whose distinct consecutive subsequences do not have different sums.
 * @author Gregory Morse
 */
public class A325777 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325777() {
    super(false, p -> A325763.sums(p, true, false) < 0);
  }
}
