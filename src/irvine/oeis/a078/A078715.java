package irvine.oeis.a078;

import irvine.oeis.base.RomanNumeralSequence;

/**
 * A078715 Palindromic Roman numerals.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A078715 extends RomanNumeralSequence {

  /** Construct the sequence. */
  public A078715() {
    super((k, s) -> s.contentEquals(new StringBuilder(s).reverse()));
  }
}
