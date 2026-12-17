package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170963 Expansion of Product_{i=1..m} (1 + x^(4*i-1)) for m = 10.
 * @author Georg Fischer
 */
public class A170963 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170963() {
    super(0, 3, 4, 10, 0);
  }
}
