package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170965 Expansion of Product_{i=1..m} (1 + x^(4*i-1)) for m = 12.
 * @author Georg Fischer
 */
public class A170965 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170965() {
    super(0, 3, 4, 12, 0);
  }
}
