package irvine.oeis.a055;

import irvine.oeis.base.DigitSumPowers;

/**
 * A055575 Sum of digits of n^4 is equal to n.
 * @author Georg Fischer
 */
public class A055575 extends DigitSumPowers {

  /** Construct the sequence. */
  public A055575() {
    super(1, 4, Output.EQUAL);
  }
}
