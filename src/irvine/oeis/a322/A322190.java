package irvine.oeis.a322;

import irvine.oeis.gf.HyperbolicPairCoefficients;

/**
 * A322190 E.g.f.: A(x,y) = (cosh(x)*cosh(y) + sinh(x) + sinh(y)) / (1 - sinh(x)*sinh(y)), where A(x,y) = Sum_{n&gt;=0} Sum_{k&gt;=0} T(n,k) * x^n*y^k/(n!*k!), as a square table of coefficients T(n,k) read by antidiagonals.
 * @author Gregory Morse
 */
public class A322190 extends HyperbolicPairCoefficients {

  /** Construct the sequence. */
  public A322190() {
    super(0, Mode.ARRAY);
  }
}
