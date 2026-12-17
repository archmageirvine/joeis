package irvine.oeis.a226;

import irvine.oeis.base.DigitSumPowers;

/**
 * A226971 Numbers k such that the sum of digits of k^7 is equal to k.
 * @author Georg Fischer, Gregory Morse
 */
public class A226971 extends DigitSumPowers {

  /** Construct the sequence. */
  public A226971() {
    super(1, 7, Output.EQUAL);
  }
}
