package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A304318 O.g.f. A(x) satisfies: [x^n] exp( n*(n-1) * x ) / A(x) = 0.
 * @author Gregory Morse
 */
public class A304318 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A304318() {
    super(n -> n.multiply(n.subtract(1)), n -> Z.ONE, 0, false, 0);
  }
}
