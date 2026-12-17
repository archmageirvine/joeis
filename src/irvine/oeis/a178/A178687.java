package irvine.oeis.a178;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A178687 Expansion of the polynomial (1+x^3)*(1+x^5)*(1+x^7)*(1+x^9)*(1+x^11).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178687 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A178687() {
    super(0, 3, 2, 5, 0);
  }
}
