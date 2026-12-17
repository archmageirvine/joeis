package irvine.oeis.a178;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A178580 Expansion of the polynomial (1+x^3)*(1+x^9)*(1+x^11)*(1+x^15)*(1+x^17)*(1+x^23).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178580 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A178580() {
    super(0, new int[] {3, 9, 11, 15, 17, 23});
  }
}
