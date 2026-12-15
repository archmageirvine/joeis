package irvine.oeis.a351;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A351980
 * @author Gregory Morse
 */
public class A351980 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A351980() {
    super(true, p -> even(p) == alternating(p) && odd(p) == evenDual(p));
  }
}
