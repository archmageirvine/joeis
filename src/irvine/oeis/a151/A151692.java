package irvine.oeis.a151;

import irvine.oeis.gf.DyadicTrinomialProduct;

/**
 * A151692 G.f.: Product_{k&gt;=2} (1 + x^(2^k-1) + x^(2^k)).
 * @author Gregory Morse
 */
public class A151692 extends DyadicTrinomialProduct {

  /** Construct the sequence. */
  public A151692() {
    super(2, 1, 1);
  }
}
