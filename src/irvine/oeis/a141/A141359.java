package irvine.oeis.a141;

import irvine.oeis.recur.NestedExponentialFixedPoint;

/**
 * A141359 E.g.f.: A(x) = exp(x*A(x)^4*exp(x^2*A(x)^8*exp(x^3*A(x)^12*exp(x^4*A(x)^16*exp(...))))), an infinite power tower.
 * @author Gregory Morse
 */
public class A141359 extends NestedExponentialFixedPoint {

  /** Construct the sequence. */
  public A141359() {
    super(4, true);
  }
}
