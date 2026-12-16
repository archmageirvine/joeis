package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247723 Number of length n+3 0..5 arrays with no disjoint pairs in any consecutive four terms having the same sum.
 * @author Gregory Morse
 */
public class A247723 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247723() {
    super(6, 4, Condition.PAIRS, 0, false);
  }
}
