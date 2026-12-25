package irvine.oeis.a141;

import irvine.oeis.recur.NestedExponentialFixedPoint;

/**
 * A141362 E.g.f.: A(x) = exp(x*A(x)^2*exp(x*A(x)^3*exp(x*A(x)^4*exp(x*A(x)^5*exp(...))))), an infinite power tower.
 * @author Gregory Morse
 */
public class A141362 extends NestedExponentialFixedPoint {

  /** Construct the sequence. */
  public A141362() {
    super(2, false);
  }
}
