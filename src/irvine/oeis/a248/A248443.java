package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248443 Number of length n+5 0..3 arrays with no three disjoint pairs in any consecutive six terms having the same sum.
 * @author Gregory Morse
 */
public class A248443 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248443() {
    super(4, 6, Condition.THREE_PAIRS, 0, false);
  }
}
