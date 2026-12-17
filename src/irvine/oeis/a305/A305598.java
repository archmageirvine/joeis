package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A305598 O.g.f. A(x) satisfies: 0 = [x^n] exp( n*(n-1) * x * A(x) ) / A(x), for n &gt; 1, with A'(0) = 2.
 * @author Gregory Morse
 */
public class A305598 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A305598() {
    super(n -> n.multiply(n.subtract(1)), n -> Z.ONE, 1, false, 2);
  }
}
