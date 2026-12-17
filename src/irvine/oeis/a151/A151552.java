package irvine.oeis.a151;

import irvine.oeis.gf.DyadicTrinomialProduct;

/**
 * A151552 G.f.: Product_{k&gt;=1} (1 + x^(2^k-1) + x^(2^k)).
 * @author Gregory Morse
 */
public class A151552 extends DyadicTrinomialProduct {

  /** Construct the sequence. */
  public A151552() {
    super(1, 1, 1);
  }
}
