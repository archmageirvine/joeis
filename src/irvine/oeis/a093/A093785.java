package irvine.oeis.a093;

import irvine.oeis.base.RomanNumeralSequence;
import irvine.util.string.Roman;

/**
 * A093785 Numbers that are divisible by every digit in their Roman numeral representation.
 * @author Georg Fischer, Gregory Morse
 */
public class A093785 extends RomanNumeralSequence {

  /** Construct the sequence. */
  public A093785() {
    super((k, s) -> s.chars().allMatch(c -> k % Roman.parse(String.valueOf((char) c)) == 0));
  }
}
