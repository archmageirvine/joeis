package irvine.oeis.a082;

import irvine.oeis.cons.RestrictedDigitHarmonicSeries;

/**
 * A082839 Decimal expansion of Kempner series Sum_{k &gt;= 1, k has no digit 0 in base 10} 1/k.
 * @author Gregory Morse
 */
public class A082839 extends RestrictedDigitHarmonicSeries {

  /** Construct the sequence. */
  public A082839() {
    super(2, 0, 0);
  }
}
