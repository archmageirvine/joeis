package irvine.oeis.a254;

import irvine.oeis.base.DigitSumPowers;

/**
 * A254000 Numbers equal to the fifth powers of the sums of their digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A254000 extends DigitSumPowers {

  /** Construct the sequence. */
  public A254000() {
    super(1, 5, Output.POWER);
  }
}
