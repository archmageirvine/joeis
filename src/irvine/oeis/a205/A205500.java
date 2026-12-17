package irvine.oeis.a205;

import irvine.oeis.gf.DivisorProductSum;

/**
 * A205500 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} x^n/n * Product_{d|n} A(d*x^n)^d ).
 * @author Gregory Morse
 */
public class A205500 extends DivisorProductSum {

  /** Construct the sequence. */
  public A205500() {
    super(Form.IMPLICIT, false, (k, d) -> d, COMMON_DEGREE, (k, d) -> d);
  }
}
