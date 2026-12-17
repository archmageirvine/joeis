package irvine.oeis.a055;

import irvine.oeis.base.DigitSumPowers;

/**
 * A055577 Numbers k such that the sum of digits of k^6 is equal to k.
 * @author Georg Fischer
 */
public class A055577 extends DigitSumPowers {

  /** Construct the sequence. */
  public A055577() {
    super(1, 6, Output.EQUAL);
  }
}
