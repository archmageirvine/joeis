package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A305141 O.g.f. A(x) satisfies: 0 = [x^n] exp( n^2 * Integral A(x)^3 dx ) / A(x), for n &gt; 0.
 * @author Gregory Morse
 */
public class A305141 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A305141() {
    super(n -> n.square(), n -> Z.ONE, 3, true, 1);
  }
}
