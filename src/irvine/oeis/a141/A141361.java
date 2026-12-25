package irvine.oeis.a141;

import irvine.oeis.recur.NestedExponentialFixedPoint;

/**
 * A141361 E.g.f.: A(x) = exp(x*A(x) * exp(x*A(x)^2 * exp(x*A(x)^3 * exp(x*A(x)^4 * exp(...))))), an infinite power tower.
 * @author Gregory Morse
 */
public class A141361 extends NestedExponentialFixedPoint {

  /** Construct the sequence. */
  public A141361() {
    super(1, false);
  }
}
