package irvine.oeis.a082;

import irvine.oeis.cons.RestrictedDigitHarmonicSeries;

/**
 * A082836 Decimal expansion of Kempner series Sum_{k &gt;= 1, k has no digit 7 in base 10} 1/k.
 * @author Gregory Morse
 */
public class A082836 extends RestrictedDigitHarmonicSeries {

  /** Construct the sequence. */
  public A082836() {
    super(2, 7, 0);
  }
}
