package irvine.oeis.a055;

import irvine.oeis.base.DigitSumPowers;

/**
 * A055569 Sum of digits of a(n)^3 is greater than or equal to a(n).
 * @author Georg Fischer, Gregory Morse
 */
public class A055569 extends DigitSumPowers {

  /** Construct the sequence. */
  public A055569() {
    super(0, 3, Output.AT_LEAST);
  }
}
