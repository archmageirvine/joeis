package irvine.oeis.a350;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A350949
 * @author Gregory Morse
 */
public class A350949 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A350949() {
    super(true, p -> even(p) == evenDual(p) && odd(p) == alternating(p));
  }
}
