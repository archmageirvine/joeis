package irvine.oeis.a205;

import irvine.oeis.gf.DivisorProductSum;

/**
 * A205491 L.g.f.: Sum_{n&gt;=1} (x^n/n) / Product_{d|n} (1 - d*x^d)^n.
 * @author Gregory Morse
 */
public class A205491 extends DivisorProductSum {

  /** Construct the sequence. */
  public A205491() {
    super(Form.LOGARITHMIC, true, (k, d) -> d, (k, d) -> d, (k, d) -> k);
  }
}
