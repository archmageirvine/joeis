package irvine.oeis.a205;

import irvine.oeis.gf.DivisorProductSum;

/**
 * A205483 L.g.f.: Sum_{n&gt;=1} x^n/n * Product_{d|n} (1 + d*x^n)^d.
 * @author Gregory Morse
 */
public class A205483 extends DivisorProductSum {

  /** Construct the sequence. */
  public A205483() {
    super(Form.LOGARITHMIC, false, (k, d) -> d, COMMON_DEGREE, (k, d) -> d);
  }
}
