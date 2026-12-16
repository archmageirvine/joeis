package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247402 Number of length n+4 0..6 arrays with no disjoint pairs in any consecutive five terms having the same sum.
 * @author Gregory Morse
 */
public class A247402 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247402() {
    super(7, 5, Condition.PAIRS, 0, false);
  }
}
