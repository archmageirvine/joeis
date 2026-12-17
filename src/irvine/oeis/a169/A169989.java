package irvine.oeis.a169;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A169989 Expansion of Product_{i=0..m-1} 1 + x^(2*i+1) for m=6.
 * @author Georg Fischer
 */
public class A169989 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A169989() {
    super(0, 1, 2, 6, 0);
  }
}
