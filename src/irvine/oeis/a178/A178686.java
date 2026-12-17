package irvine.oeis.a178;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A178686 Expansion of the polynomial (1+x^3)*(1+x^5)*(1+x^7)*(1+x^9).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178686 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A178686() {
    super(0, 3, 2, 4, 0);
  }
}
