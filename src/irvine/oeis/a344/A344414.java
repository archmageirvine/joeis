package irvine.oeis.a344;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A344414 Heinz numbers of integer partitions whose sum is at most twice their greatest part.
 * @author Gregory Morse
 */
public class A344414 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A344414() {
    super(false, p -> sum(p) <= 2L * p[0]);
  }
}
