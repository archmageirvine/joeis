package irvine.oeis.a061;

import irvine.oeis.base.DigitSumPowers;

/**
 * A061210 Numbers which are the fourth powers of their digit sum.
 * @author Georg Fischer, Gregory Morse
 */
public class A061210 extends DigitSumPowers {

  /** Construct the sequence. */
  public A061210() {
    super(1, 4, Output.POWER);
  }
}
