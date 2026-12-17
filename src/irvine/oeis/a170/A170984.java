package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170984 Expansion of (Product_{i=1..m-1} (1 + x^(4*i-1))) * (1 + x^(2*m-1)) for m = 12.
 * @author Georg Fischer
 */
public class A170984 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170984() {
    super(0, 3, 4, 11, 23);
  }
}
