package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170971 Expansion of Product_{i=0..m-1} (1 + x^(4*i+1)) for m = 8.
 * @author Georg Fischer
 */
public class A170971 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170971() {
    super(0, 1, 4, 8, 0);
  }
}
