package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248445 Number of length n+5 0..5 arrays with no three disjoint pairs in any consecutive six terms having the same sum.
 * @author Gregory Morse
 */
public class A248445 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248445() {
    super(6, 6, Condition.THREE_PAIRS, 0, false);
  }
}
