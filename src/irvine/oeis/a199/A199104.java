package irvine.oeis.a199;

import irvine.oeis.gf.NonlinearExponentialSequence;

/**
 * A199104 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} A(x^n)/(1-x)^n * x^n/n ).
 * @author Gregory Morse
 */
public class A199104 extends NonlinearExponentialSequence {

  /** Construct the sequence. */
  public A199104() {
    super(0, (k, b) -> SZ.multiply(SZ.pow(SZ.subtract(SZ.one(), SZ.x()), -k), SZ.substitute(b, k)));
  }
}
