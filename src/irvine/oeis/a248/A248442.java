package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248442 Number of length n+5 0..2 arrays with no three disjoint pairs in any consecutive six terms having the same sum.
 * @author Gregory Morse
 */
public class A248442 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248442() {
    super(3, 6, Condition.THREE_PAIRS, 0, false);
  }
}
