package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248442
 * @author Gregory Morse
 */
public class A248442 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248442() {
    super(3, 6, Condition.THREE_PAIRS, 0, false);
  }
}
