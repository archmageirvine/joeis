package irvine.oeis.a105;

import irvine.oeis.base.RomanNumeralSequence;

/**
 * A105416 Numbers that are pandigital in Roman numerals using each of the symbols I, V, X, L, C, D and M exactly once.
 * @author Georg Fischer, Gregory Morse
 */
public class A105416 extends RomanNumeralSequence {

  /** Construct the sequence. */
  public A105416() {
    super((k, s) -> s.length() == 7 && s.chars().distinct().count() == 7);
  }
}
