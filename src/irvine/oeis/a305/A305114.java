package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialProduct;

/**
 * A305114 O.g.f. A(x) satisfies: [x^n] exp( x*A(x) ) * (n^2 + 1 - A(x)) = 0 for n &gt;= 0.
 * @author Gregory Morse
 */
public class A305114 extends ImplicitExponentialProduct {

  /** Construct the sequence. */
  public A305114() {
    super(n -> Z.ONE, n -> n.square().add(1), n -> Z.ONE, false);
  }
}
