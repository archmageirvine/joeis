package irvine.oeis.a046;

import irvine.oeis.base.DigitSumPowers;

/**
 * A046459 Dudeney numbers: integers equal to the sum of the digits of their cubes.
 * @author Georg Fischer, Gregory Morse
 */
public class A046459 extends DigitSumPowers {

  /** Construct the sequence. */
  public A046459() {
    super(1, 3, Output.EQUAL);
  }
}
