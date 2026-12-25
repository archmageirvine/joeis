package irvine.oeis.a140;

import irvine.oeis.cons.RestrictedDigitHarmonicSeries;

/**
 * A140502 Decimal expansion of the sum of the series 1/9 + 1/19 + 1/29 + 1/39 + 1/49 + ... where the denominators have exactly one 9.
 * @author Gregory Morse
 */
public class A140502 extends RestrictedDigitHarmonicSeries {

  /** Construct the sequence. */
  public A140502() {
    super(2, 9, 1);
  }
}
