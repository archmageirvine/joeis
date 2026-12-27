package irvine.oeis.a181;

import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A181060 a(n) is the smallest positive multiple of n whose decimal digits are all 0, 1 or 2.
 * @author Gregory Morse
 */
public class A181060 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A181060() {
    super(1, Mode.ANY, 0b0000000111, false);
  }
}
