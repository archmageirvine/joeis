package irvine.oeis.a178;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A178697 Expansion of the polynomial (1+x^3)*(1+x^5)*(1+x^7)*(1+x^9)*(1+x^11)*(1+x^13)*(1+x^15)*(1+x^17)*(1+x^19)*(1+x^21).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178697 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A178697() {
    super(0, 3, 2, 10, 0);
  }
}
