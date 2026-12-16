package irvine.oeis.a350;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A350947 Heinz numbers of integer partitions with the same number of even parts, odd parts, even conjugate parts, and odd conjugate parts.
 * @author Gregory Morse
 */
public class A350947 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A350947() {
    super(true, p -> even(p) == odd(p) && evenDual(p) == alternating(p) && odd(p) == alternating(p));
  }
}
