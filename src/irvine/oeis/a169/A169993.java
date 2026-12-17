package irvine.oeis.a169;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A169993 Expansion of Product_{i=0..m-1} (1 + x^(2*i+1)) for m=10.
 * @author Georg Fischer
 */
public class A169993 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A169993() {
    super(0, 1, 2, 10, 0);
  }
}
