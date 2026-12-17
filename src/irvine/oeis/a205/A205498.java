package irvine.oeis.a205;

import irvine.oeis.gf.DivisorProductSum;

/**
 * A205498 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} x^n/n * Product_{d|n} A(n*x^d/d) ).
 * @author Gregory Morse
 */
public class A205498 extends DivisorProductSum {

  /** Construct the sequence. */
  public A205498() {
    super(Form.IMPLICIT, false, (k, d) -> k / d, (k, d) -> d, (k, d) -> 1);
  }
}
