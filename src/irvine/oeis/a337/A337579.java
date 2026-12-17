package irvine.oeis.a337;

import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A337579 O.g.f. A(x) satisfies: [x^n] exp( n*(n+1)^2 * x ) / A(x)^((n+1)^2) = 0 for n&gt;0.
 * @author Gregory Morse
 */
public class A337579 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A337579() {
    super(n -> n.multiply(n.add(1).square()), n -> n.add(1).square(), 0, false, 1);
  }
}
