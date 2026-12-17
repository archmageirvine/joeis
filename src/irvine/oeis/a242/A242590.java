package irvine.oeis.a242;

import irvine.oeis.base.RomanNumeralSequence;

/**
 * A242590 Numbers whose representation in Roman numerals is horizontally symmetrical.
 * @author Georg Fischer, Gregory Morse
 */
public class A242590 extends RomanNumeralSequence {

  /** Construct the sequence. */
  public A242590() {
    super((k, s) -> s.matches("[IXCD]+"));
  }
}
