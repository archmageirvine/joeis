package irvine.oeis.a055;

import irvine.oeis.base.DigitSumPowers;

/**
 * A055576 Sum of digits of a(n)^5 is equal to a(n).
 * @author Georg Fischer, Gregory Morse
 */
public class A055576 extends DigitSumPowers {

  /** Construct the sequence. */
  public A055576() {
    super(1, 5, Output.EQUAL);
  }
}
