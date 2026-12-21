package irvine.oeis.a200;

import irvine.oeis.gf.ImplicitBinomialLogarithm;

/**
 * A200212 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} [Sum_{k=0..n} C(n,k)^3 * x^k*A(x)^(n-k)] * x^n/n ).
 * @author Gregory Morse
 */
public class A200212 extends ImplicitBinomialLogarithm {

  /** Construct the sequence. */
  public A200212() {
    super(n -> 3, 1, (n, k) -> n - k);
  }
}
