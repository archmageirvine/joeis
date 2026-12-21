package irvine.oeis.a198;

import irvine.oeis.gf.ImplicitBinomialLogarithm;

/**
 * A198946 G.f.: A(x) = exp( Sum_{n&gt;=1} [Sum_{k=0..n} C(n,k)^n * A(x)^k] * x^n/n ).
 * @author Gregory Morse
 */
public class A198946 extends ImplicitBinomialLogarithm {

  /** Construct the sequence. */
  public A198946() {
    super(n -> n, 0, (n, k) -> k);
  }
}
