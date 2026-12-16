package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248444 Number of length n+5 0..4 arrays with no three disjoint pairs in any consecutive six terms having the same sum.
 * @author Gregory Morse
 */
public class A248444 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248444() {
    super(5, 6, Condition.THREE_PAIRS, 0, false);
  }
}
