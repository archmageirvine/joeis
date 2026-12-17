package irvine.oeis.a317;

import irvine.oeis.gf.ImplicitExponentialProduct;

/**
 * A317337 O.g.f. A(x) satisfies: [x^n] exp( n^3*x*A(x) ) * (n+1 - n*A(x)) = 0 for n&gt;=1.
 * @author Gregory Morse
 */
public class A317337 extends ImplicitExponentialProduct {

  /** Construct the sequence. */
  public A317337() {
    super(n -> n.pow(3), n -> n.add(1), n -> n, false);
  }
}
