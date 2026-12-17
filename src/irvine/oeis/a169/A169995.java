package irvine.oeis.a169;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A169995 Expansion of Product_{i=0..m-1} (1 + x^(2*i+1)) for m=12.
 * @author Georg Fischer
 */
public class A169995 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A169995() {
    super(0, 1, 2, 12, 0);
  }
}
