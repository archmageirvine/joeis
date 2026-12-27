package irvine.oeis.a382;

import irvine.oeis.gf.BivariateBinomialProduct;

/**
 * A382979 a(n) = [(x*y)^n]  Product_{k&gt;=1} 1/(1 - x^k + y^k).
 * @author Gregory Morse
 */
public class A382979 extends BivariateBinomialProduct {

  /** Construct the sequence. */
  public A382979() {
    super(-1, 1, -1, Power.CONSTANT, Support.ALL, true);
  }
}
