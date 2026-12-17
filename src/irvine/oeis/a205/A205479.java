package irvine.oeis.a205;

import irvine.oeis.gf.DivisorProductSum;

/**
 * A205479 L.g.f.: Sum_{n&gt;=1} (x^n/n) * Product_{d|n} (1 + d*x^n).
 * @author Gregory Morse
 */
public class A205479 extends DivisorProductSum {

  /** Construct the sequence. */
  public A205479() {
    super(Form.LOGARITHMIC, false, (k, d) -> d, COMMON_DEGREE, (k, d) -> 1);
  }
}
