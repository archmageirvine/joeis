package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialProduct;

/**
 * A305116 O.g.f. A(x) satisfies: [x^n] exp( n^2 * x*A(x) ) * (n + 1 - A(x)) = 0 for n &gt;= 0, where A(0) = 1.
 * @author Gregory Morse
 */
public class A305116 extends ImplicitExponentialProduct {

  /** Construct the sequence. */
  public A305116() {
    super(n -> n.square(), n -> n.add(1), n -> Z.ONE, false);
  }
}
