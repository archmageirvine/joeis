package irvine.oeis.a141;

import irvine.oeis.recur.NestedExponentialFixedPoint;

/**
 * A141356 E.g.f.: A(x) = exp(x*A(x)*exp(x^2*A(x)^2*exp(x^3*A(x)^3*exp(x^4*A(x)^4*exp(...))))), an infinite power tower.
 * @author Gregory Morse
 */
public class A141356 extends NestedExponentialFixedPoint {

  /** Construct the sequence. */
  public A141356() {
    super(1, true);
  }
}
