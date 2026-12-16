package irvine.oeis.a350;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A350949 Heinz numbers of integer partitions with as many even parts as even conjugate parts and as many odd parts as odd conjugate parts.
 * @author Gregory Morse
 */
public class A350949 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A350949() {
    super(true, p -> even(p) == evenDual(p) && odd(p) == alternating(p));
  }
}
