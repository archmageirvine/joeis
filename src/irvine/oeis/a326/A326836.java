package irvine.oeis.a326;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A326836 Heinz numbers of integer partitions whose maximum part divides their sum.
 * @author Gregory Morse
 */
public class A326836 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A326836() {
    super(false, p -> sum(p) % p[0] == 0);
  }
}
