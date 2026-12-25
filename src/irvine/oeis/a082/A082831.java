package irvine.oeis.a082;

import irvine.oeis.cons.RestrictedDigitHarmonicSeries;

/**
 * A082831 Decimal expansion of Sum_{k &gt;= 1, k has no digit 2 in base 10} 1/k.
 * @author Gregory Morse
 */
public class A082831 extends RestrictedDigitHarmonicSeries {

  /** Construct the sequence. */
  public A082831() {
    super(2, 2, 0);
  }
}
