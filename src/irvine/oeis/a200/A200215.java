package irvine.oeis.a200;

import irvine.oeis.gf.ImplicitBinomialLogarithm;

/**
 * A200215 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} (Sum_{k=0..n} C(n,k)^3 * x^k*A(x)^k) * x^n*A(x)^n/n ).
 * @author Gregory Morse
 */
public class A200215 extends ImplicitBinomialLogarithm {

  /** Construct the sequence. */
  public A200215() {
    super(n -> 3, 1, (n, k) -> n + k);
  }
}
