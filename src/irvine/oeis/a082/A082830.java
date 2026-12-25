package irvine.oeis.a082;

import irvine.oeis.cons.RestrictedDigitHarmonicSeries;

/**
 * A082830 Decimal expansion of Kempner series Sum_{k&gt;=1, k has no digit 1 in base 10} 1/k.
 * @author Gregory Morse
 */
public class A082830 extends RestrictedDigitHarmonicSeries {

  /** Construct the sequence. */
  public A082830() {
    super(2, 1, 0);
  }
}
