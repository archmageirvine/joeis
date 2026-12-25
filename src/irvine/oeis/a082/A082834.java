package irvine.oeis.a082;

import irvine.oeis.cons.RestrictedDigitHarmonicSeries;

/**
 * A082834 Decimal expansion of Kempner series Sum_{k&gt;=1, k has no digit 5 in base 10} 1/k.
 * @author Gregory Morse
 */
public class A082834 extends RestrictedDigitHarmonicSeries {

  /** Construct the sequence. */
  public A082834() {
    super(2, 5, 0);
  }
}
