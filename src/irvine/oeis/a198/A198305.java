package irvine.oeis.a198;

import irvine.oeis.gf.DivisorProductSum;

/**
 * A198305 L.g.f.: Sum_{n&gt;=1} (x^n/n) / Product_{d|n} (1 - n*x^d/d).
 * @author Gregory Morse
 */
public class A198305 extends DivisorProductSum {

  /** Construct the sequence. */
  public A198305() {
    super(Form.LOGARITHMIC, true, (k, d) -> k / d, (k, d) -> d, (k, d) -> 1);
  }
}
