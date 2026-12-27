package irvine.oeis.a382;

import irvine.oeis.gf.BivariateBinomialProduct;

/**
 * A382948 a(n) = [(x*y)^n] Product_{k&gt;=1} (1 + x^k + y^k)^k.
 * @author Gregory Morse
 */
public class A382948 extends BivariateBinomialProduct {

  /** Construct the sequence. */
  public A382948() {
    super(1, 1, 1, Power.FACTOR, Support.ALL, true);
  }
}
