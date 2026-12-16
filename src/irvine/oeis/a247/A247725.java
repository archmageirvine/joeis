package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247725 Number of length n+3 0..7 arrays with no disjoint pairs in any consecutive four terms having the same sum.
 * @author Gregory Morse
 */
public class A247725 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247725() {
    super(8, 4, Condition.PAIRS, 0, false);
  }
}
