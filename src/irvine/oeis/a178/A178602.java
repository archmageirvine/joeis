package irvine.oeis.a178;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A178602 Expansion of the polynomial (1+x^3)*(1+x^11)*(1+x^15)*(1+x^23).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178602 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A178602() {
    super(0, new int[] {3, 11, 15, 23});
  }
}
