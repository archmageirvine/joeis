package irvine.oeis.a178;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A178696 Expansion of the polynomial (1+x^3)*(1+x^5)*(1+x^7)*(1+x^9)*(1+x^11)*(1+x^13)*(1+x^15)*(1+x^17)*(1+x^19).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178696 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A178696() {
    super(0, 3, 2, 9, 0);
  }
}
