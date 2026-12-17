package irvine.oeis.a205;

import irvine.oeis.gf.DivisorProductSum;

/**
 * A205489 L.g.f.: Sum_{n&gt;=1} (x^n/n) / Product_{d|n} (1 - d*x^n)^d.
 * @author Gregory Morse
 */
public class A205489 extends DivisorProductSum {

  /** Construct the sequence. */
  public A205489() {
    super(Form.LOGARITHMIC, true, (k, d) -> d, COMMON_DEGREE, (k, d) -> d);
  }
}
