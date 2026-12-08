package irvine.oeis.a198;

import irvine.oeis.gf.NonlinearExponentialSequence;

/**
 * A198413 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} A(x)^n * A(x^n) * x^n/n ).
 * @author Gregory Morse
 */
public class A198413 extends NonlinearExponentialSequence {

  /** Construct the sequence. */
  public A198413() {
    super(0, (k, b) -> SZ.multiply(SZ.pow(b, k), SZ.substitute(b, k)));
  }
}
