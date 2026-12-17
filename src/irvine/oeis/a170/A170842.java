package irvine.oeis.a170;

import irvine.oeis.gf.DyadicTrinomialProduct;

/**
 * A170842 G.f.: Product_{k&gt;=1} (1 + 2x^(2^k-1) + 3x^(2^k)).
 * @author Gregory Morse
 */
public class A170842 extends DyadicTrinomialProduct {

  /** Construct the sequence. */
  public A170842() {
    super(1, 2, 3);
  }
}
