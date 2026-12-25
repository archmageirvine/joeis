package irvine.oeis.a082;

import irvine.oeis.cons.RestrictedDigitHarmonicSeries;

/**
 * A082835 Decimal expansion of Kempner series Sum_{k &gt;= 1, k has no digit 6 in base 10} 1/k.
 * @author Gregory Morse
 */
public class A082835 extends RestrictedDigitHarmonicSeries {

  /** Construct the sequence. */
  public A082835() {
    super(2, 6, 0);
  }
}
