package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325399 Heinz numbers of integer partitions whose k-th differences are strictly decreasing for all k &gt;= 0.
 * @author Gregory Morse
 */
public class A325399 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325399() {
    super(true, p -> A325397.monotone(p, false, true));
  }
}
