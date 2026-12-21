package irvine.oeis.a198;

import irvine.oeis.gf.ImplicitBinomialLogarithm;

/**
 * A198944 G.f.: A(x) = exp( Sum_{n&gt;=1} [Sum_{k=0..n} C(n,k)^3 * x^k*A(x)^k] * x^n/n ).
 * @author Gregory Morse
 */
public class A198944 extends ImplicitBinomialLogarithm {

  /** Construct the sequence. */
  public A198944() {
    super(n -> 3, 1, (n, k) -> k);
  }
}
