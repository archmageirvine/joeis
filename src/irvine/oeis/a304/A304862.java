package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A304862 O.g.f. A(x) satisfies: 0 = [x^n] exp( n*(n+1) * Integral 1/A(x) dx ) / A(x), for n &gt; 0.
 * @author Gregory Morse
 */
public class A304862 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A304862() {
    super(n -> n.multiply(n.add(1)), n -> Z.ONE, -1, true, 2);
  }
}
