package irvine.oeis.a198;

import irvine.oeis.gf.ImplicitBinomialLogarithm;

/**
 * A198950 G.f.: A(x) = exp( Sum_{n&gt;=1} [Sum_{k=0..n} C(n,k)^3 * x^k / A(x)^k] * x^n/n ).
 * @author Gregory Morse
 */
public class A198950 extends ImplicitBinomialLogarithm {

  /** Construct the sequence. */
  public A198950() {
    super(n -> 3, 1, (n, k) -> -k);
  }
}
