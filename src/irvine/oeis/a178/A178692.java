package irvine.oeis.a178;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A178692 Expansion of the polynomial (1+x^3)*(1+x^5)*(1+x^7)*(1+x^9)*(1+x^11)*(1+x^13)*(1+x^15).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178692 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A178692() {
    super(0, 3, 2, 7, 0);
  }
}
