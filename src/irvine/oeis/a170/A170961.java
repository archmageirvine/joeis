package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170961 Expansion of Product_{i=1..m} (1 + x^(4*i-1)) for m = 8.
 * @author Georg Fischer
 */
public class A170961 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170961() {
    super(0, 3, 4, 8, 0);
  }
}
