package irvine.oeis.a337;

import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A337576 O.g.f. A(x) satisfies: [x^n] exp( n^2*(n+1) * x ) / A(x)^(n+1) = 0 for n &gt; 0.
 * @author Gregory Morse
 */
public class A337576 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A337576() {
    super(n -> n.square().multiply(n.add(1)), n -> n.add(1), 0, false, 1);
  }
}
