package irvine.oeis.a151;

import irvine.oeis.gf.DyadicTrinomialProduct;

/**
 * A151693 G.f.: Product_{k&gt;=0} (1 + 2*x^(2^k-1) + 2*x^(2^k)).
 * @author Gregory Morse
 */
public class A151693 extends DyadicTrinomialProduct {

  /** Construct the sequence. */
  public A151693() {
    super(0, 2, 2);
  }
}
