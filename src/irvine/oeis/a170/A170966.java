package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170966 Expansion of Product_{i=0..m-1} (1 + x^(4*i+1)) for m = 3.
 * @author Georg Fischer
 */
public class A170966 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170966() {
    super(0, 1, 4, 3, 0);
  }
}
