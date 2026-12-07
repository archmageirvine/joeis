package irvine.oeis.a347;

import irvine.oeis.base.LastDigitProductSequence;

/**
 * A347746 Positive integers that are equal both to the product of two integers ending with 4 and to that of two integers ending with 6.
 * integers ending with 6.
 * @author Gregory Morse
 */
public class A347746 extends LastDigitProductSequence {

  /** Construct the sequence. */
  public A347746() {
    super(16, 20, true, 4, 6);
  }
}
