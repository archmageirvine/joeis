package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325764 Heinz numbers of integer partitions whose distinct consecutive subsequences have distinct sums that cover an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A325764 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325764() {
    super(true, p -> A325763.sums(p, true, false) == sum(p));
  }
}
