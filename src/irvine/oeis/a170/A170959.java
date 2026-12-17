package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170959 Expansion of Product_{i=1..m} (1 + x^(4*i-1)) for m = 6.
 * @author Georg Fischer
 */
public class A170959 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170959() {
    super(0, 3, 4, 6, 0);
  }
}
