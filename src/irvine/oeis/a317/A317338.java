package irvine.oeis.a317;

import irvine.oeis.gf.ImplicitExponentialProduct;

/**
 * A317338 O.g.f. A(x) satisfies: [x^n] exp( n*x*A(x) ) * (n+1 - n*A(x)) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A317338 extends ImplicitExponentialProduct {

  /** Construct the sequence. */
  public A317338() {
    super(n -> n, n -> n.add(1), n -> n, false);
  }
}
