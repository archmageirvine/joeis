package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A305147 O.g.f. A(x) satisfies: 0 = [x^n] exp( n^2 * Integral 1/A(x)^2 dx ) / A(x), for n &gt; 0.
 * @author Gregory Morse
 */
public class A305147 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A305147() {
    super(n -> n.square(), n -> Z.ONE, -2, true, 1);
  }
}
