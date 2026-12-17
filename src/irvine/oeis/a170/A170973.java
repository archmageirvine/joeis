package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170973 Expansion of Product_{i=0..m-1} (1 + x^(4*i+1)) for m = 10.
 * @author Georg Fischer
 */
public class A170973 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170973() {
    super(0, 1, 4, 10, 0);
  }
}
