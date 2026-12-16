package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248446 Number of length n+5 0..6 arrays with no three disjoint pairs in any consecutive six terms having the same sum.
 * @author Gregory Morse
 */
public class A248446 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248446() {
    super(7, 6, Condition.THREE_PAIRS, 0, false);
  }
}
