package irvine.oeis.a141;

import irvine.oeis.recur.NestedExponentialFixedPoint;

/**
 * A141358 E.g.f.: A(x) = exp(x*A(x)^3*exp(x^2*A(x)^6*exp(x^3*A(x)^9*exp(x^4*A(x)^12*exp(...))))), an infinite power tower.
 * @author Gregory Morse
 */
public class A141358 extends NestedExponentialFixedPoint {

  /** Construct the sequence. */
  public A141358() {
    super(3, true);
  }
}
