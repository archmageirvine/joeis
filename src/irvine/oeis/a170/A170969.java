package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170969 Expansion of Product_{i=0..m-1} (1 + x^(4*i+1)) for m = 6.
 * @author Georg Fischer
 */
public class A170969 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170969() {
    super(0, 1, 4, 6, 0);
  }
}
