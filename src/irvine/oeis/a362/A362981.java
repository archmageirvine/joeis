package irvine.oeis.a362;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A362981 Heinz numbers of integer partitions such that 2*(least part) &gt;= greatest part.
 * @author Gregory Morse
 */
public class A362981 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A362981() {
    super(true, p -> 2L * p[p.length - 1] >= p[0]);
  }
}
