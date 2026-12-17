package irvine.oeis.a170;

import irvine.oeis.FiniteBinomialProduct;

/**
 * A170975 Expansion of Product_{i=0..m-1} (1 + x^(4*i+1)) for m = 12.
 * @author Georg Fischer
 */
public class A170975 extends FiniteBinomialProduct {

  /** Construct the sequence. */
  public A170975() {
    super(0, 1, 4, 12, 0);
  }
}
