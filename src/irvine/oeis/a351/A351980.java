package irvine.oeis.a351;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A351980 Heinz numbers of integer partitions with as many even parts as odd conjugate parts and as many odd parts as even conjugate parts.
 * @author Gregory Morse
 */
public class A351980 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A351980() {
    super(true, p -> even(p) == alternating(p) && odd(p) == evenDual(p));
  }
}
