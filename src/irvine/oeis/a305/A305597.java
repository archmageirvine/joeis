package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A305597 O.g.f. A(x) satisfies: 0 = [x^n] exp( n*(n-1) * x * A(x) ) / A(x), for n &gt; 1, with A'(0) = 1.
 * @author Gregory Morse
 */
public class A305597 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A305597() {
    super(n -> n.multiply(n.subtract(1)), n -> Z.ONE, 1, false, 1);
  }
}
