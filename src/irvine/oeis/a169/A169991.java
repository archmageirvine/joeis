package irvine.oeis.a169;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A169991 Expansion of Product_{i=0..m-1} (1 + x^(2*i+1)) for m=8.
 * @author Georg Fischer
 */
public class A169991 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A169991() {
    super(0, 1, 2, 8, 0);
  }
}
