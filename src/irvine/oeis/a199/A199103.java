package irvine.oeis.a199;

import irvine.oeis.gf.NonlinearExponentialSequence;

/**
 * A199103 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1}  (1+x)^n * A(x^n) * x^n/n ).
 * @author Gregory Morse
 */
public class A199103 extends NonlinearExponentialSequence {

  /** Construct the sequence. */
  public A199103() {
    super(0, (k, b) -> SZ.multiply(SZ.pow(SZ.add(SZ.one(), SZ.x()), k), SZ.substitute(b, k)));
  }
}
