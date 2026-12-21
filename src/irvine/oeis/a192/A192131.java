package irvine.oeis.a192;

import irvine.oeis.gf.ImplicitBinomialLogarithm;

/**
 * A192131 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} (Sum_{k=0..n} C(n,k)^3*A(x)^k) * x^n/n ).
 * @author Gregory Morse
 */
public class A192131 extends ImplicitBinomialLogarithm {

  /** Construct the sequence. */
  public A192131() {
    super(n -> 3, 0, (n, k) -> k);
  }
}
