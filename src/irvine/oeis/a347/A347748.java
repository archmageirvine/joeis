package irvine.oeis.a347;

import irvine.oeis.base.LastDigitProductCountSequence;

/**
 * A347748 Number of positive integers with n digits that are equal both to the product of two integers ending with 4 and to that of two integers ending with 6.
 * 4 and to that of two integers ending with 6.
 * @author Gregory Morse
 */
public class A347748 extends LastDigitProductCountSequence {

  /** Construct the sequence. */
  public A347748() {
    super(4, 6, true);
  }
}
