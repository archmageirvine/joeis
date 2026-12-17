package irvine.oeis.a205;

import irvine.oeis.gf.DivisorProductSum;

/**
 * A205481 L.g.f.: Sum_{n&gt;=1} x^n/n * Product_{d|n} (1 + d*x^(n/d))^d.
 * @author Gregory Morse
 */
public class A205481 extends DivisorProductSum {

  /** Construct the sequence. */
  public A205481() {
    super(Form.LOGARITHMIC, false, (k, d) -> d, (k, d) -> k / d, (k, d) -> d);
  }
}
