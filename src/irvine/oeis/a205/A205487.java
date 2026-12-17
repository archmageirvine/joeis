package irvine.oeis.a205;

import irvine.oeis.gf.DivisorProductSum;

/**
 * A205487 L.g.f.: Sum_{n&gt;=1} (x^n/n) / Product_{d|n} (1 - d*x^(n/d))^d.
 * @author Gregory Morse
 */
public class A205487 extends DivisorProductSum {

  /** Construct the sequence. */
  public A205487() {
    super(Form.LOGARITHMIC, true, (k, d) -> d, (k, d) -> k / d, (k, d) -> d);
  }
}
