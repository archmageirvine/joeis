package irvine.oeis.a337;

import irvine.oeis.gf.LogarithmicDerivative;

/**
 * A337950 L.g.f.: -log( Sum_{n=-oo..+oo} (-2)^n * (2*x)^(n^2) ) = Sum_{n&gt;=1} a(n) * x^n/n.
 * @author Gregory Morse
 */
public class A337950 extends LogarithmicDerivative {

  /** Construct the sequence. */
  public A337950() {
    super(4, true);
  }
}
