package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170958 Expansion of Product_{i=1..m} (1 + x^(4*i-1)) for m = 5.
 * @author Georg Fischer
 */
public class A170958 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170958() {
    super(0, 3, 4, 5, 0);
  }
}
