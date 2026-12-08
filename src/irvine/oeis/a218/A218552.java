package irvine.oeis.a218;

import irvine.oeis.gf.ProductExponentialSequence;

/**
 * A218552 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} x^n/n * Product_{k&gt;=1} (1 + x^(n*k)*A(x^k)^n) ).
 * @author Gregory Morse
 */
public class A218552 extends ProductExponentialSequence {

  /** Construct the sequence. */
  public A218552() {
    super(false, false, Prefactor.NONE);
  }
}
