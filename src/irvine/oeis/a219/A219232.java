package irvine.oeis.a219;

import irvine.oeis.gf.ProductExponentialSequence;

/**
 * A219232 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} x^n/n * Product_{k&gt;=1} (1 + x^(n*k)*A(x^n)^k) ).
 * @author Gregory Morse
 */
public class A219232 extends ProductExponentialSequence {

  /** Construct the sequence. */
  public A219232() {
    super(false, true, Prefactor.NONE);
  }
}
