package irvine.oeis.a105;

import irvine.oeis.base.RomanNumeralSequence;

/**
 * A105417 Numbers that are pandigital in Roman numerals, using each of the symbols I, V, X, L, C, D and M at least once.
 * @author Georg Fischer, Gregory Morse
 */
public class A105417 extends RomanNumeralSequence {

  /** Construct the sequence. */
  public A105417() {
    super((k, s) -> s.chars().distinct().count() == 7);
  }
}
