package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialProduct;

/**
 * A304858 O.g.f. A(x) satisfies: [x^n] exp( x*A(x) ) * ((n+1)^2 - A(x)) = 0 for n &gt;= 0.
 * @author Gregory Morse
 */
public class A304858 extends ImplicitExponentialProduct {

  /** Construct the sequence. */
  public A304858() {
    super(n -> Z.ONE, n -> n.add(1).square(), n -> Z.ONE, false);
  }
}
