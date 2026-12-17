package irvine.oeis.a169;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A169990 Expansion of Product_{i=0..m-1} (1 + x^(2*i+1)) for m=7.
 * @author Georg Fischer
 */
public class A169990 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A169990() {
    super(0, 1, 2, 7, 0);
  }
}
