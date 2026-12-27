package irvine.oeis.a322;

import irvine.oeis.gf.BivariateBinomialProduct;

/**
 * A322213 a(n) = coefficient of x^n*y^n in Product_{n&gt;=1} (1 - (x^n + y^n)).
 * @author Gregory Morse
 */
public class A322213 extends BivariateBinomialProduct {

  /** Construct the sequence. */
  public A322213() {
    super(-1, -1, 1, Power.CONSTANT, Support.ALL, true);
  }
}
