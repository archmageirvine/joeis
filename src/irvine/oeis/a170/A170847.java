package irvine.oeis.a170;

import irvine.oeis.gf.DyadicTrinomialProduct;

/**
 * A170847 G.f.: Product_{k&gt;=0} (1 + 3x^(2^k-1) + 2x^(2^k)).
 * @author Gregory Morse
 */
public class A170847 extends DyadicTrinomialProduct {

  /** Construct the sequence. */
  public A170847() {
    super(0, 3, 2);
  }
}
