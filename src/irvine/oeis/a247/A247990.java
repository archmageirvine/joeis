package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247990 Number of length n+5 0..3 arrays with no disjoint triples in any consecutive six terms having the same sum.
 * @author Gregory Morse
 */
public class A247990 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247990() {
    super(4, 6, Condition.MEAN, 3, false);
  }
}
