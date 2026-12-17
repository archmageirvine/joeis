package irvine.oeis.a055;

import irvine.oeis.base.DigitSumPowers;

/**
 * A055570 Sum of digits of (a(n)^4) is greater than or equal to a(n).
 * @author Georg Fischer, Gregory Morse
 */
public class A055570 extends DigitSumPowers {

  /** Construct the sequence. */
  public A055570() {
    super(0, 4, Output.AT_LEAST);
  }
}
