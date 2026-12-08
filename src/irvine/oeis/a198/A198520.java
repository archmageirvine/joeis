package irvine.oeis.a198;

import irvine.oeis.gf.NonlinearExponentialSequence;

/**
 * A198520 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} A(x)^n / A(x^n) * x^n/n ).
 * @author Gregory Morse
 */
public class A198520 extends NonlinearExponentialSequence {

  /** Construct the sequence. */
  public A198520() {
    super(0, (k, b) -> SZ.multiply(SZ.pow(b, k), SZ.inverse(SZ.substitute(b, k))));
  }
}
