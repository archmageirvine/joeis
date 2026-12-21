package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325778 Heinz numbers of integer partitions whose distinct consecutive subsequences have different sums.
 * @author Gregory Morse
 */
public class A325778 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325778() {
    super(true, p -> A325763.sums(p, true, false) >= 0);
  }
}
