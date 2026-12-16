package irvine.oeis.a350;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A350946 Heinz numbers of integer partitions with as many even parts as odd parts and as many even conjugate parts as odd conjugate parts.
 * @author Gregory Morse
 */
public class A350946 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A350946() {
    super(true, p -> even(p) == odd(p) && evenDual(p) == alternating(p));
  }
}
