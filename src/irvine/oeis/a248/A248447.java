package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248447 Number of length n+5 0..7 arrays with no three disjoint pairs in any consecutive six terms having the same sum.
 * @author Gregory Morse
 */
public class A248447 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248447() {
    super(8, 6, Condition.THREE_PAIRS, 0, false);
  }
}
