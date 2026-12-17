package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A305138 O.g.f. A(x) satisfies: 0 = [x^n] exp( n^3 * Integral A(x) dx ) / A(x), for n &gt; 0.
 * @author Gregory Morse
 */
public class A305138 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A305138() {
    super(n -> n.pow(3), n -> Z.ONE, 1, true, 1);
  }
}
