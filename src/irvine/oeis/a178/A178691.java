package irvine.oeis.a178;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A178691 Expansion of the polynomial (1+x^3)*(1+x^5)*(1+x^7)*(1+x^9)*(1+x^11)*(1+x^13).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178691 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A178691() {
    super(0, 3, 2, 6, 0);
  }
}
