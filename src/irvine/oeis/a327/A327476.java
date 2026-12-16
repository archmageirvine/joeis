package irvine.oeis.a327;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A327476 Heinz numbers of integer partitions whose mean A326567/A326568 is not a part.
 * @author Gregory Morse
 */
public class A327476 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A327476() {
    super(true, p -> sum(p) % p.length != 0 || !contains(p, sum(p) / p.length));
  }
}
