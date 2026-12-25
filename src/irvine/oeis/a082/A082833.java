package irvine.oeis.a082;

import irvine.oeis.cons.RestrictedDigitHarmonicSeries;

/**
 * A082833 Decimal expansion of Kempner series Sum_{k &gt;= 1, k has no digit 4 in base 10} 1/k.
 * @author Gregory Morse
 */
public class A082833 extends RestrictedDigitHarmonicSeries {

  /** Construct the sequence. */
  public A082833() {
    super(2, 4, 0);
  }
}
