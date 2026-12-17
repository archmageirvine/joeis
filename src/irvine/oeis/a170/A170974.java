package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170974 Expansion of Product_{i=0..m-1} (1 + x^(4*i+1)) for m = 11.
 * @author Georg Fischer
 */
public class A170974 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170974() {
    super(0, 1, 4, 11, 0);
  }
}
