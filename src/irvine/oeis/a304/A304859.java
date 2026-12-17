package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialProduct;

/**
 * A304859 O.g.f. A(x) satisfies: [x^n] exp( x*A(x) ) * ((n+1)^3 - A(x)) = 0 for n &gt;= 0.
 * @author Gregory Morse
 */
public class A304859 extends ImplicitExponentialProduct {

  /** Construct the sequence. */
  public A304859() {
    super(n -> Z.ONE, n -> n.add(1).pow(3), n -> Z.ONE, false);
  }
}
