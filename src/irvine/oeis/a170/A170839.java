package irvine.oeis.a170;

import irvine.oeis.gf.DyadicTrinomialProduct;

/**
 * A170839 G.f.: Product_{k&gt;=1} (1 + x^(2^k-1) + 3x^(2^k)).
 * @author Gregory Morse
 */
public class A170839 extends DyadicTrinomialProduct {

  /** Construct the sequence. */
  public A170839() {
    super(1, 1, 3);
  }
}
