package irvine.oeis.a061;

import irvine.oeis.base.DigitSumPowers;

/**
 * A061209 Numbers which are the cubes of their digit sum.
 * @author Georg Fischer, Gregory Morse
 */
public class A061209 extends DigitSumPowers {

  /** Construct the sequence. */
  public A061209() {
    super(1, 3, Output.POWER);
  }
}
