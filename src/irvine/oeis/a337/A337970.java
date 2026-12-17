package irvine.oeis.a337;

import irvine.oeis.gf.LogarithmicDerivative;

/**
 * A337970 L.g.f.: -log( Sum_{n=-oo..+oo} (-p)^n * (p*x)^(n^2) ) = Sum_{n&gt;=1} a(n) * x^n/n, where p = sqrt(5).
 * @author Gregory Morse
 */
public class A337970 extends LogarithmicDerivative {

  /** Construct the sequence. */
  public A337970() {
    super(5, true);
  }
}
