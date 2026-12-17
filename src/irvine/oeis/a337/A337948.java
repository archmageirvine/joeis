package irvine.oeis.a337;

import irvine.oeis.gf.LogarithmicDerivative;

/**
 * A337948 L.g.f.: -log( Sum_{n=-oo..+oo} (-p)^n * (p*x)^(n^2) ) = Sum_{n&gt;=1} a(n) * x^n/n, where p = sqrt(2).
 * @author Gregory Morse
 */
public class A337948 extends LogarithmicDerivative {

  /** Construct the sequence. */
  public A337948() {
    super(2, true);
  }
}
