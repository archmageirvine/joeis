package irvine.oeis.a199;

import irvine.oeis.gf.ImplicitBinomialLogarithm;

/**
 * A199875 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} [Sum_{k=0..n} C(n,k)^3 * x^k] * x^n*A(x)^n/n ).
 * @author Gregory Morse
 */
public class A199875 extends ImplicitBinomialLogarithm {

  /** Construct the sequence. */
  public A199875() {
    super(n -> 3, 1, (n, k) -> n);
  }
}
