package irvine.oeis.a195;

import irvine.oeis.base.RomanNumeralSequence;

/**
 * A195526 Numbers written with two Roman numerals.
 * @author Georg Fischer, Gregory Morse
 */
public class A195526 extends RomanNumeralSequence {

  /** Construct the sequence. */
  public A195526() {
    super((k, s) -> s.length() == 2);
  }
}
