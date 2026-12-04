package irvine.oeis.a348;

import irvine.oeis.base.LastDigitProductSequence;

/**
 * A348545 Positive integers with final digit 9 that are equal to the product of two integers ending with the same digit.
 * digit.
 * @author Gregory Morse
 */
public class A348545 extends LastDigitProductSequence {

  /** Construct the sequence. */
  public A348545() {
    super(9, 10, false, 3, 7);
  }
}
