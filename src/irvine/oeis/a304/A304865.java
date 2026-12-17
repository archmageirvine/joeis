package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A304865 O.g.f. A(x) satisfies: [x^n] exp( n*(n+4) * x ) / A(x) = 0 for n&gt;0.
 * @author Gregory Morse
 */
public class A304865 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A304865() {
    super(n -> n.multiply(n.add(4)), n -> Z.ONE, 0, false, 5);
  }
}
