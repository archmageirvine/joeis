package irvine.oeis.a151;

import irvine.oeis.gf.DyadicTrinomialProduct;

/**
 * A151694 G.f.: Product_{k&gt;=1} (1 + 2*x^(2^k-1) + 2*x^(2^k)).
 * @author Gregory Morse
 */
public class A151694 extends DyadicTrinomialProduct {

  /** Construct the sequence. */
  public A151694() {
    super(1, 2, 2);
  }
}
