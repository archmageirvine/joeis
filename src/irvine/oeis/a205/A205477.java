package irvine.oeis.a205;

import irvine.oeis.gf.DivisorProductSum;

/**
 * A205477 L.g.f.: Sum_{n&gt;=1} (x^n/n) * Product_{d|n} (1 + n*x^d/d).
 * @author Gregory Morse
 */
public class A205477 extends DivisorProductSum {

  /** Construct the sequence. */
  public A205477() {
    super(Form.LOGARITHMIC, false, (k, d) -> k / d, (k, d) -> d, (k, d) -> 1);
  }
}
