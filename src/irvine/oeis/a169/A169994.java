package irvine.oeis.a169;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A169994 Expansion of Product_{i=0..m-1} (1 + x^(2*i+1)) for m=11.
 * @author Georg Fischer
 */
public class A169994 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A169994() {
    super(0, 1, 2, 11, 0);
  }
}
