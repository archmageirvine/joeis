package irvine.oeis.a170;

import irvine.oeis.gf.DyadicTrinomialProduct;

/**
 * A170844 G.f.: Product_{k&gt;=0} (1 + 3x^(2^k-1) + x^(2^k)).
 * @author Gregory Morse
 */
public class A170844 extends DyadicTrinomialProduct {

  /** Construct the sequence. */
  public A170844() {
    super(0, 3, 1);
  }
}
