package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248486 Number of length n+5 0..5 arrays with some three disjoint pairs in each consecutive six terms having the same sum.
 * @author Gregory Morse
 */
public class A248486 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248486() {
    super(6, 6, Condition.THREE_PAIRS, 0, true);
  }
}
