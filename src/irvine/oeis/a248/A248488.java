package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248488 Number of length n+5 0..7 arrays with some three disjoint pairs in each consecutive six terms having the same sum.
 * @author Gregory Morse
 */
public class A248488 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248488() {
    super(8, 6, Condition.THREE_PAIRS, 0, true);
  }
}
