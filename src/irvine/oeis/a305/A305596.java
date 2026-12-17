package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A305596 O.g.f. A(x) satisfies: 0 = [x^n] exp( n*(n-1) * x * A(x) ) / A(x), for n &gt; 0, with A'(0) = 0.
 * @author Gregory Morse
 */
public class A305596 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A305596() {
    super(n -> n.multiply(n.subtract(1)), n -> Z.ONE, 1, false, 0);
  }
}
