package irvine.oeis.a170;

import irvine.oeis.gf.DyadicTrinomialProduct;

/**
 * A170840 G.f.: Product_{k&gt;=2} (1 + x^(2^k-1) + 3x^(2^k)).
 * @author Gregory Morse
 */
public class A170840 extends DyadicTrinomialProduct {

  /** Construct the sequence. */
  public A170840() {
    super(2, 1, 3);
  }
}
