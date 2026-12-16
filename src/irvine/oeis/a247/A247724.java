package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247724 Number of length n+3 0..6 arrays with no disjoint pairs in any consecutive four terms having the same sum.
 * @author Gregory Morse
 */
public class A247724 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247724() {
    super(7, 4, Condition.PAIRS, 0, false);
  }
}
