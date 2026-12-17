package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialProduct;

/**
 * A305107 O.g.f. A(x) satisfies: [x^n] exp( n * x*A(x)^2 ) * (n + 1 - A(x)) = 0 for n &gt; 0.
 * @author Gregory Morse
 */
public class A305107 extends ImplicitExponentialProduct {

  /** Construct the sequence. */
  public A305107() {
    super(n -> n, n -> n.add(1), n -> Z.ONE, true);
  }
}
