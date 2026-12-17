package irvine.oeis.a178;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A178651 Expansion of the polynomial (1+x^3)*(1+x^11)*(1+x^15)*(1+x^19)*(1+x^23)*(1+x^27)*(1+x^35).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178651 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A178651() {
    super(0, new int[] {3, 11, 15, 19, 23, 27, 35});
  }
}
