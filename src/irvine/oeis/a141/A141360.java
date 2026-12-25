package irvine.oeis.a141;

import irvine.oeis.recur.NestedExponentialFixedPoint;

/**
 * A141360 E.g.f.: A(x) = exp(x*exp(x*A(x)*exp(x*A(x)^2*exp(x*A(x)^3*exp(...))))), an infinite power tower.
 * @author Gregory Morse
 */
public class A141360 extends NestedExponentialFixedPoint {

  /** Construct the sequence. */
  public A141360() {
    super(0, false);
  }
}
