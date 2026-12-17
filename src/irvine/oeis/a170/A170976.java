package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170976 Expansion of (Product_{i=1..m-1} (1 + x^(4*i-1))) * (1 + x^(2*m-1)) for m = 4.
 * @author Georg Fischer
 */
public class A170976 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170976() {
    super(0, 3, 4, 3, 7);
  }
}
