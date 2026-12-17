package irvine.oeis.a205;

import irvine.oeis.gf.DivisorProductSum;

/**
 * A205544 G.f.: Sum_{n&gt;=0} x^n / Product_{d|n} (1-d*x).
 * @author Gregory Morse
 */
public class A205544 extends DivisorProductSum {

  /** Construct the sequence. */
  public A205544() {
    super(Form.ORDINARY, true, (k, d) -> d, (k, d) -> 1, (k, d) -> 1);
  }
}
