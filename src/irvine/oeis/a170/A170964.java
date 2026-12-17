package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170964 Expansion of Product_{i=1..m} (1 + x^(4*i-1)) for m = 11.
 * @author Georg Fischer
 */
public class A170964 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170964() {
    super(0, 3, 4, 11, 0);
  }
}
