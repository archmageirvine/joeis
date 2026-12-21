package irvine.oeis.a326;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A326645 Heinz numbers of integer partitions whose mean and geometric mean are both integers.
 * @author Gregory Morse
 */
public class A326645 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A326645() {
    super(false, p -> sum(p) % p.length == 0 && A326623.integralMean(p));
  }
}
