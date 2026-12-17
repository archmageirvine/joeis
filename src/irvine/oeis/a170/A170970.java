package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170970 Expansion of Product_{i=0..m-1} (1 + x^(4*i+1)) for m = 7.
 * @author Georg Fischer
 */
public class A170970 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170970() {
    super(0, 1, 4, 7, 0);
  }
}
