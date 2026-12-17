package irvine.oeis.a193;

import irvine.oeis.gf.DivisorProductSum;

/**
 * A193201 G.f.: A(x) = Sum_{n&gt;=0} x^n / Product_{d|n} (1 - x^d)^(n/d).
 * @author Gregory Morse
 */
public class A193201 extends DivisorProductSum {

  /** Construct the sequence. */
  public A193201() {
    super(Form.ORDINARY, true, (k, d) -> 1, (k, d) -> d, (k, d) -> k / d);
  }
}
