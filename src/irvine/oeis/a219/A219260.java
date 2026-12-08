package irvine.oeis.a219;

import irvine.oeis.gf.ProductExponentialSequence;

/**
 * A219260 G.f. satisfies: A(x) = exp(Sum_{n&gt;=1} x^n*A(x)^n/n * Product_{k&gt;=1} (1 + x^(n*k)*A(x^k)^n)).
 * @author Gregory Morse
 */
public class A219260 extends ProductExponentialSequence {

  /** Construct the sequence. */
  public A219260() {
    super(false, false, Prefactor.POWER);
  }
}
