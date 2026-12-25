package irvine.oeis.a082;

import irvine.oeis.cons.RestrictedDigitHarmonicSeries;

/**
 * A082837 Decimal expansion of Kempner series Sum_{k &gt;= 1, k has no digit 8 in base 10} 1/k.
 * @author Gregory Morse
 */
public class A082837 extends RestrictedDigitHarmonicSeries {

  /** Construct the sequence. */
  public A082837() {
    super(2, 8, 0);
  }
}
