package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A304864 O.g.f. A(x) satisfies: [x^n] exp( n*(n+3) * x ) / A(x) = 0 for n&gt;0.
 * @author Gregory Morse
 */
public class A304864 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A304864() {
    super(n -> n.multiply(n.add(3)), n -> Z.ONE, 0, false, 4);
  }
}
