package irvine.oeis.a141;

import irvine.oeis.recur.NestedExponentialFixedPoint;

/**
 * A141357 E.g.f.: A(x) = exp(x*A(x)^2*exp(x^2*A(x)^4*exp(x^3*A(x)^6*exp(x^4*A(x)^8*exp(...))))), an infinite power tower.
 * @author Gregory Morse
 */
public class A141357 extends NestedExponentialFixedPoint {

  /** Construct the sequence. */
  public A141357() {
    super(2, true);
  }
}
