package irvine.oeis.a205;

import irvine.oeis.gf.DivisorProductSum;

/**
 * A205485 L.g.f.: Sum_{n&gt;=1} x^n/n * Product_{d|n} (1 + d*x^d)^n.
 * @author Gregory Morse
 */
public class A205485 extends DivisorProductSum {

  /** Construct the sequence. */
  public A205485() {
    super(Form.LOGARITHMIC, false, (k, d) -> d, (k, d) -> d, (k, d) -> k);
  }
}
