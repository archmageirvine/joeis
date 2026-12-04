package irvine.oeis.a348;

import irvine.oeis.base.LastDigitProductSequence;

/**
 * A348544 Positive integers that are equal both to the product of two integers ending with 3 and to that of two integers ending with 7.
 * integers ending with 7.
 * @author Gregory Morse
 */
public class A348544 extends LastDigitProductSequence {

  /** Construct the sequence. */
  public A348544() {
    super(9, 10, true, 3, 7);
  }
}
