package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247991 Number of length n+5 0..4 arrays with no disjoint triples in any consecutive six terms having the same sum.
 * @author Gregory Morse
 */
public class A247991 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247991() {
    super(5, 6, Condition.MEAN, 3, false);
  }
}
