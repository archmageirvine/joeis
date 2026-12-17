package irvine.oeis.a215;

import irvine.oeis.base.RomanNumeralSequence;

/**
 * A215121 Strobogrammatic palindromic numbers in their Roman numeral representation.
 * @author Georg Fischer, Gregory Morse
 */
public class A215121 extends RomanNumeralSequence {

  /** Construct the sequence. */
  public A215121() {
    super((k, s) -> s.matches("[IX]+") && s.contentEquals(new StringBuilder(s).reverse()));
  }
}
