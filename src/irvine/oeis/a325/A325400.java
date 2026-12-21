package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325400 Heinz numbers of reversed integer partitions whose k-th differences are weakly increasing for all k &gt;= 0.
 * @author Gregory Morse
 */
public class A325400 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325400() {
    super(true, p -> A325397.monotone(p, true, false));
  }
}
