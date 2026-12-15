package irvine.oeis.a350;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A350945
 * @author Gregory Morse
 */
public class A350945 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A350945() {
    super(true, p -> even(p) == evenDual(p));
  }
}
