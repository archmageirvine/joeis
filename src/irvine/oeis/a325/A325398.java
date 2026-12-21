package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325398 Heinz numbers of reversed integer partitions whose k-th differences are strictly increasing for all k &gt;= 0.
 * @author Gregory Morse
 */
public class A325398 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325398() {
    super(true, p -> A325397.monotone(p, true, true));
  }
}
