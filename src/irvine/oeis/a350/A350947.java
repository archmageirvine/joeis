package irvine.oeis.a350;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A350947
 * @author Gregory Morse
 */
public class A350947 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A350947() {
    super(true, p -> even(p) == odd(p) && evenDual(p) == alternating(p) && odd(p) == alternating(p));
  }
}
