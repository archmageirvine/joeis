package irvine.oeis.a322;

import irvine.oeis.gf.HyperbolicPairCoefficients;

/**
 * A322194 E.g.f.: S(x,y) = (sinh(x) + sinh(y)) / (1 - sinh(x)*sinh(y)), where S(x,y) = Sum_{n&gt;=0} Sum_{k=0..2*n+1} T(n,k) * x^(2*n+1-k)*y^k/((2*n+1-k)!*k!), as a triangle of coefficients T(n,k) read by rows.
 * @author Gregory Morse
 */
public class A322194 extends HyperbolicPairCoefficients {

  /** Construct the sequence. */
  public A322194() {
    super(1, Mode.ODD);
  }
}
