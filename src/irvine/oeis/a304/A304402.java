package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A304402 O.g.f. A(x) satisfies: [x^n] exp( n^2 * x*A(x) ) / A(x) = 0 for n &gt; 0.
 * @author Gregory Morse
 */
public class A304402 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A304402() {
    super(n -> n.square(), n -> Z.ONE, 1, false, 1);
  }
}
