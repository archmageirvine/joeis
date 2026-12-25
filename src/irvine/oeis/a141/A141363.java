package irvine.oeis.a141;

import irvine.oeis.recur.NestedExponentialFixedPoint;

/**
 * A141363 E.g.f.: A(x) = exp(x*A(x)^3*exp(x*A(x)^4*exp(x*A(x)^5*exp(x*A(x)^6*exp(...))))), an infinite power tower.
 * @author Gregory Morse
 */
public class A141363 extends NestedExponentialFixedPoint {

  /** Construct the sequence. */
  public A141363() {
    super(3, false);
  }
}
