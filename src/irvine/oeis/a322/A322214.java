package irvine.oeis.a322;

import irvine.oeis.gf.BivariateBinomialProduct;

/**
 * A322214 a(n) = coefficient of x^n*y^n in Product_{n&gt;=1} (1 - (x^n + y^n))^3.
 * @author Gregory Morse
 */
public class A322214 extends BivariateBinomialProduct {

  /** Construct the sequence. */
  public A322214() {
    super(-1, -1, 3, Power.CONSTANT, Support.ALL, true);
  }
}
