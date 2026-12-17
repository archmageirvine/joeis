package irvine.oeis.a198;

import irvine.oeis.gf.DivisorProductSum;

/**
 * A198299 L.g.f.: Sum_{n&gt;=1} (x^n/n) / Product_{d|n} (1 - d*x^n).
 * @author Gregory Morse
 */
public class A198299 extends DivisorProductSum {

  /** Construct the sequence. */
  public A198299() {
    super(Form.LOGARITHMIC, true, (k, d) -> d, COMMON_DEGREE, (k, d) -> 1);
  }
}
