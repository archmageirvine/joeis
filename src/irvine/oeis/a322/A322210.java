package irvine.oeis.a322;

import irvine.oeis.gf.BivariateBinomialProduct;

/**
 * A322210 G.f.: P(x,y) = Product_{n&gt;=1} 1/(1 - (x^n + y^n)), where P(x,y) = Sum_{n&gt;=0} Sum_{k&gt;=0} T(n,k) * x^n*y^k, as  a square table of coefficients T(n,k) read by antidiagonals.
 * @author Gregory Morse
 */
public class A322210 extends BivariateBinomialProduct {

  /** Construct the sequence. */
  public A322210() {
    super(-1, -1, -1, Power.CONSTANT, Support.ALL, false);
  }
}
