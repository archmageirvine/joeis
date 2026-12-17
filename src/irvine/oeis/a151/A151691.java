package irvine.oeis.a151;

import irvine.oeis.gf.DyadicTrinomialProduct;

/**
 * A151691 G.f.: Product_{k&gt;=1} (1 + 2*x^(2^k-1) + x^(2^k)).
 * @author Gregory Morse
 */
public class A151691 extends DyadicTrinomialProduct {

  /** Construct the sequence. */
  public A151691() {
    super(1, 2, 1);
  }
}
