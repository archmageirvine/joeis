package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170977 Expansion of (Product_{i=1..m-1} (1 + x^(4*i-1))) * (1 + x^(2*m-1)) for m = 5.
 * @author Georg Fischer
 */
public class A170977 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170977() {
    super(0, 3, 4, 4, 9);
  }
}
