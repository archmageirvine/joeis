package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248487 Number of length n+5 0..6 arrays with some three disjoint pairs in each consecutive six terms having the same sum.
 * @author Gregory Morse
 */
public class A248487 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248487() {
    super(7, 6, Condition.THREE_PAIRS, 0, true);
  }
}
