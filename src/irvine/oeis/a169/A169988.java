package irvine.oeis.a169;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A169988 Expansion of Product_{i=0..m-1} (1 + x^(2*i+1)) for m=5.
 * @author Georg Fischer
 */
public class A169988 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A169988() {
    super(0, 1, 2, 5, 0);
  }
}
