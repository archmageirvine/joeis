package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialProduct;

/**
 * A304401 O.g.f. A(x) satisfies: [x^n] exp( n^3 * x*A(x) ) * (2 - A(x)) = 0 for n &gt; 0.
 * @author Gregory Morse
 */
public class A304401 extends ImplicitExponentialProduct {

  /** Construct the sequence. */
  public A304401() {
    super(n -> n.pow(3), n -> Z.TWO, n -> Z.ONE, false);
  }
}
