package irvine.oeis.a169;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A169992 Expansion of Product_{i=0..m-1} (1 + x^(2*i+1)) for m=9.
 * @author Georg Fischer
 */
public class A169992 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A169992() {
    super(0, 1, 2, 9, 0);
  }
}
