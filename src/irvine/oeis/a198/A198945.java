package irvine.oeis.a198;

import irvine.oeis.gf.ImplicitBinomialLogarithm;

/**
 * A198945 G.f.: A(x) = exp( Sum_{n&gt;=1} [Sum_{k=0..n} C(n,k)^n * x^k*A(x)^k] * x^n/n ).
 * @author Gregory Morse
 */
public class A198945 extends ImplicitBinomialLogarithm {

  /** Construct the sequence. */
  public A198945() {
    super(n -> n, 1, (n, k) -> k);
  }
}
