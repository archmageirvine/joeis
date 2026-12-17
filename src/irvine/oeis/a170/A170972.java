package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170972 Expansion of Product_{i=0..m-1} (1 + x^(4*i+1)) for m = 9.
 * @author Georg Fischer
 */
public class A170972 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170972() {
    super(0, 1, 4, 9, 0);
  }
}
