package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A305144 O.g.f. A(x) satisfies: 0 = [x^n] exp( n^2 * Integral 1/A(x) dx ) / A(x), for n &gt; 0.
 * @author Gregory Morse
 */
public class A305144 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A305144() {
    super(n -> n.square(), n -> Z.ONE, -1, true, 1);
  }
}
