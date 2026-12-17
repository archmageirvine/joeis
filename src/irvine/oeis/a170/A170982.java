package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170982 Expansion of (Product_{i=1..m-1} (1 + x^(4*i-1))) * (1 + x^(2*m-1)) for m = 10.
 * @author Georg Fischer
 */
public class A170982 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170982() {
    super(0, 3, 4, 9, 19);
  }
}
