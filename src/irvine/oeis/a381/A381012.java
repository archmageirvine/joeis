package irvine.oeis.a381;

import irvine.oeis.gf.BivariateBinomialProduct;

/**
 * A381012 a(n) = [(x*y)^n] Product_{k&gt;=1} (1 - x^k - y^k)^n.
 * @author Gregory Morse
 */
public class A381012 extends BivariateBinomialProduct {

  /** Construct the sequence. */
  public A381012() {
    super(-1, -1, 1, Power.INDEX, Support.ALL, true);
  }
}
