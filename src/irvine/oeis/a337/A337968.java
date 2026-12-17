package irvine.oeis.a337;

import irvine.oeis.gf.LogarithmicDerivative;

/**
 * A337968 L.g.f.: -log( Sum_{n=-oo..+oo} (-p)^n * (p*x)^(n^2) ) = Sum_{n&gt;=1} a(n) * x^n/n, where p = sqrt(3).
 * @author Gregory Morse
 */
public class A337968 extends LogarithmicDerivative {

  /** Construct the sequence. */
  public A337968() {
    super(3, true);
  }
}
