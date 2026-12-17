package irvine.oeis.a055;

import irvine.oeis.base.DigitSumPowers;

/**
 * A055571 Sum of digits of a(n)^5 is greater than or equal to a(n).
 * @author Georg Fischer, Gregory Morse
 */
public class A055571 extends DigitSumPowers {

  /** Construct the sequence. */
  public A055571() {
    super(1, 5, Output.AT_LEAST);
  }
}
