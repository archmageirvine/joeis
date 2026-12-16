package irvine.oeis.a327;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A327473 Heinz numbers of integer partitions whose mean A326567/A326568 is a part.
 * @author Gregory Morse
 */
public class A327473 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A327473() {
    super(false, p -> sum(p) % p.length == 0 && contains(p, sum(p) / p.length));
  }
}
