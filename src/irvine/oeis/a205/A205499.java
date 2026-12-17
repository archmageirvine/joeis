package irvine.oeis.a205;

import irvine.oeis.gf.DivisorProductSum;

/**
 * A205499 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} x^n/n * Product_{d|n} A(d*x^n) ).
 * @author Gregory Morse
 */
public class A205499 extends DivisorProductSum {

  /** Construct the sequence. */
  public A205499() {
    super(Form.IMPLICIT, false, (k, d) -> d, COMMON_DEGREE, (k, d) -> 1);
  }
}
