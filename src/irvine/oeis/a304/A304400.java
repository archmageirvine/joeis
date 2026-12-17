package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialProduct;

/**
 * A304400 O.g.f. A(x) satisfies: [x^n] exp( n^2 * x*A(x) ) * (2 - A(x)) = 0 for n &gt; 0.
 * @author Gregory Morse
 */
public class A304400 extends ImplicitExponentialProduct {

  /** Construct the sequence. */
  public A304400() {
    super(n -> n.square(), n -> Z.TWO, n -> Z.ONE, false);
  }
}
