package irvine.oeis.a192;

import irvine.oeis.gf.ImplicitBinomialLogarithm;

/**
 * A192204 G.f.: A(x) = exp( Sum_{n&gt;=1} (Sum_{k=0..n} C(n,k)^4*A(x)^k) * x^n/n ).
 * @author Gregory Morse
 */
public class A192204 extends ImplicitBinomialLogarithm {

  /** Construct the sequence. */
  public A192204() {
    super(n -> 4, 0, (n, k) -> k);
  }
}
