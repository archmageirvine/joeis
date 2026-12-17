package irvine.oeis.a055;

import irvine.oeis.base.DigitSumPowers;

/**
 * A055572 Sum of digits of a(n)^6 is greater than or equal to a(n).
 * @author Georg Fischer, Gregory Morse
 */
public class A055572 extends DigitSumPowers {

  /** Construct the sequence. */
  public A055572() {
    super(0, 6, Output.AT_LEAST);
  }
}
