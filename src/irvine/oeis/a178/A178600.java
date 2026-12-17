package irvine.oeis.a178;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A178600 Expansion of the polynomial (1+x^3)*(1+x^11).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178600 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A178600() {
    super(0, 3, 8, 2, 0);
  }
}
