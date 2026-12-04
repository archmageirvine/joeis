package irvine.oeis.a348;

import irvine.oeis.base.LastDigitProductCountSequence;

/**
 * A348546 Number of positive integers with n digits that are equal both to the product of two integers ending with 3 and to that of two integers ending with 7.
 * 3 and to that of two integers ending with 7.
 * @author Gregory Morse
 */
public class A348546 extends LastDigitProductCountSequence {

  /** Construct the sequence. */
  public A348546() {
    super(3, 7, true);
  }
}
