package irvine.oeis.a322;

import irvine.oeis.gf.BivariateBinomialProduct;

/**
 * A322198 a(n) is the coefficient of x^n*y^n in Product_{n&gt;=1} 1/(1 - x^(2*n-1) - y^(2*n-1)).
 * @author Gregory Morse
 */
public class A322198 extends BivariateBinomialProduct {

  /** Construct the sequence. */
  public A322198() {
    super(-1, -1, -1, Power.CONSTANT, Support.ODD, true);
  }
}
