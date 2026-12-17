package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A304863 O.g.f. A(x) satisfies: [x^n] exp( n*(n+2) * x ) / A(x) = 0 for n&gt;0.
 * @author Gregory Morse
 */
public class A304863 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A304863() {
    super(n -> n.multiply(n.add(2)), n -> Z.ONE, 0, false, 3);
  }
}
