package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialProduct;

/**
 * A305108 O.g.f. A(x) satisfies: [x^n] exp( n^2 * x*A(x)^2 ) * (2 - A(x)) = 0 for n &gt; 0.
 * @author Gregory Morse
 */
public class A305108 extends ImplicitExponentialProduct {

  /** Construct the sequence. */
  public A305108() {
    super(n -> n.square(), n -> Z.TWO, n -> Z.ONE, true);
  }
}
