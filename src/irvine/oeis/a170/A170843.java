package irvine.oeis.a170;

import irvine.oeis.gf.DyadicTrinomialProduct;

/**
 * A170843 G.f.: Product_{k&gt;=2} (1 + 2x^(2^k-1) + 3x^(2^k)).
 * @author Gregory Morse
 */
public class A170843 extends DyadicTrinomialProduct {

  /** Construct the sequence. */
  public A170843() {
    super(2, 2, 3);
  }
}
