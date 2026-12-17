package irvine.oeis.a337;

import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A337458 O.g.f. A(x) satisfies: [x^n] exp( n*(n+1) * x ) / A(x)^(n+1) = 0 for n &gt; 0.
 * @author Gregory Morse
 */
public class A337458 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A337458() {
    super(n -> n.multiply(n.add(1)), n -> n.add(1), 0, false, 1);
  }
}
