package irvine.oeis.a082;

import irvine.oeis.cons.RestrictedDigitHarmonicSeries;

/**
 * A082832 Decimal expansion of Sum_{k &gt;= 1, k has no digit 3 in base 10} 1/k.
 * @author Gregory Morse
 */
public class A082832 extends RestrictedDigitHarmonicSeries {

  /** Construct the sequence. */
  public A082832() {
    super(2, 3, 0);
  }
}
