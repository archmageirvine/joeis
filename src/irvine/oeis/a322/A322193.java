package irvine.oeis.a322;

import irvine.oeis.gf.HyperbolicPairCoefficients;

/**
 * A322193 E.g.f.: C(x,y) = cosh(x)*cosh(y) / (1 - sinh(x)*sinh(y)), where C(x,y) = Sum_{n&gt;=0} Sum_{k=0..2*n} T(n,k) * x^(2*n-k)*y^k/((2*n-k)!*k!), as a triangle of coefficients T(n,k) read by rows.
 * @author Gregory Morse
 */
public class A322193 extends HyperbolicPairCoefficients {

  /** Construct the sequence. */
  public A322193() {
    super(0, Mode.EVEN);
  }
}
