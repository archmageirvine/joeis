package irvine.oeis.a322;

import irvine.oeis.gf.BivariateBinomialProduct;

/**
 * A322215 G.f.: P(x,y) = Product_{n&gt;=1} (1 - (x^n + y^n))^3, where P(x,y) = Sum_{n&gt;=0} Sum_{k&gt;=0} T(n,k) * x^n*y^k, as  a square table of coefficients T(n,k) read by antidiagonals.
 * @author Gregory Morse
 */
public class A322215 extends BivariateBinomialProduct {

  /** Construct the sequence. */
  public A322215() {
    super(-1, -1, 3, Power.CONSTANT, Support.ALL, false);
  }
}
