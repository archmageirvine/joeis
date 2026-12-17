package irvine.oeis.a093;

import irvine.oeis.base.RomanNumeralSequence;
import irvine.util.string.Roman;

/**
 * A093703 Numbers whose Roman numeral representation, reversed, is a Roman numeral.
 * @author Georg Fischer, Gregory Morse
 */
public class A093703 extends RomanNumeralSequence {

  private static boolean isRoman(final String s) {
    return Roman.roman(Roman.parse(s)).equals(s);
  }

  /** Construct the sequence. */
  public A093703() {
    super((k, s) -> isRoman(new StringBuilder(s).reverse().toString()));
  }
}
