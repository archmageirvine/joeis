package irvine.oeis.a170;

import irvine.oeis.gf.DyadicTrinomialProduct;

/**
 * A170850 G.f.: Product_{k&gt;=0} (1 + 3x^(2^k-1) + 3x^(2^k)).
 * @author Gregory Morse
 */
public class A170850 extends DyadicTrinomialProduct {

  /** Construct the sequence. */
  public A170850() {
    super(0, 3, 3);
  }
}
