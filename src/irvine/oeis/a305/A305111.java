package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialProduct;

/**
 * A305111 O.g.f. A(x) satisfies: [x^n] exp( n * x*A(x) ) * (n - A(x)) = 0 for n &gt;= 0.
 * @author Gregory Morse
 */
public class A305111 extends ImplicitExponentialProduct {

  /** Construct the sequence. */
  public A305111() {
    super(n -> n, n -> n, n -> Z.ONE, false);
  }
}
