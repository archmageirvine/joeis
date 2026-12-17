package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170978 Expansion of Product_{i=1..m-1} (1 + x^(4*i-1)) * (1 + x^(2*m-1)) for m = 6.
 * @author Georg Fischer
 */
public class A170978 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170978() {
    super(0, 3, 4, 5, 11);
  }
}
