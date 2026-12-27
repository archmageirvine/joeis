package irvine.oeis.a322;

import irvine.oeis.gf.BivariateBinomialProduct;

/**
 * A322211 a(n) = coefficient of x^n*y^n in Product_{n&gt;=1} 1/(1 - (x^n + y^n)).
 * @author Gregory Morse
 */
public class A322211 extends BivariateBinomialProduct {

  /** Construct the sequence. */
  public A322211() {
    super(-1, -1, -1, Power.CONSTANT, Support.ALL, true);
  }
}
