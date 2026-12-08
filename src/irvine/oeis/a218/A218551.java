package irvine.oeis.a218;

import irvine.oeis.gf.ProductExponentialSequence;

/**
 * A218551 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} x^n/n * Product_{k&gt;=1} 1/(1 - x^(n*k)*A(x^k)^n) ).
 * @author Gregory Morse
 */
public class A218551 extends ProductExponentialSequence {

  /** Construct the sequence. */
  public A218551() {
    super(true, false, Prefactor.NONE);
  }
}
