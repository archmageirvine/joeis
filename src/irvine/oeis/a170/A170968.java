package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170968 Expansion of Product_{i=0..m-1} (1 + x^(4*i+1)) for m = 5.
 * @author Georg Fischer
 */
public class A170968 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170968() {
    super(0, 1, 4, 5, 0);
  }
}
