package irvine.oeis.a219;

import irvine.oeis.gf.ProductExponentialSequence;

/**
 * A219231 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} x^n/n * Product_{k&gt;=1} 1/(1 - x^(n*k)*A(x^n)^k) ).
 * @author Gregory Morse
 */
public class A219231 extends ProductExponentialSequence {

  /** Construct the sequence. */
  public A219231() {
    super(true, true, Prefactor.NONE);
  }
}
