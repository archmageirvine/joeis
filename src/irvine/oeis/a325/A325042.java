package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325042 Heinz numbers of integer partitions whose product of parts is one fewer than their sum.
 * @author Gregory Morse
 */
public class A325042 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325042() {
    super(false, p -> product(p) + 1 == sum(p));
  }
}
