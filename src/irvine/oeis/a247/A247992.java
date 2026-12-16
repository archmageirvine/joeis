package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247992 Number of length n+5 0..5 arrays with no disjoint triples in any consecutive six terms having the same sum.
 * @author Gregory Morse
 */
public class A247992 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247992() {
    super(6, 6, Condition.MEAN, 3, false);
  }
}
