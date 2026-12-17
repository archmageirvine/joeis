package irvine.oeis.a205;

import irvine.oeis.gf.DivisorProductSum;

/**
 * A205501 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} x^n/n * Product_{d|n} A(d*x^d)^n ).
 * @author Gregory Morse
 */
public class A205501 extends DivisorProductSum {

  /** Construct the sequence. */
  public A205501() {
    super(Form.IMPLICIT, false, (k, d) -> d, (k, d) -> d, (k, d) -> k);
  }
}
