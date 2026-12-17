package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialProduct;

/**
 * A305115 O.g.f. A(x) satisfies: [x^n] exp( n * x*A(x) ) * (n^2 + 1 - A(x)) = 0 for n &gt;= 0.
 * @author Gregory Morse
 */
public class A305115 extends ImplicitExponentialProduct {

  /** Construct the sequence. */
  public A305115() {
    super(n -> n, n -> n.square().add(1), n -> Z.ONE, false);
  }
}
