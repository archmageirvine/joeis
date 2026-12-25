package irvine.oeis.a082;

import irvine.oeis.cons.RestrictedDigitHarmonicSeries;

/**
 * A082838 Decimal expansion of Kempner series Sum_{k&gt;=1, k has no digit 9 in base 10} 1/k.
 * @author Gregory Morse
 */
public class A082838 extends RestrictedDigitHarmonicSeries {

  /** Construct the sequence. */
  public A082838() {
    super(2, 9, 0);
  }
}
