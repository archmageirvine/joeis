package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170962 Expansion of Product_{i=1..m} (1 + x^(4*i-1)) for m = 9.
 * @author Georg Fischer
 */
public class A170962 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170962() {
    super(0, 3, 4, 9, 0);
  }
}
