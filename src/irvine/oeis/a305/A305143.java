package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A305143 O.g.f. A(x) satisfies: 0 = [x^n] exp( n^2 * Integral A(x)^4 dx ) / A(x), for n &gt; 0.
 * @author Gregory Morse
 */
public class A305143 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A305143() {
    super(n -> n.square(), n -> Z.ONE, 4, true, 1);
  }
}
