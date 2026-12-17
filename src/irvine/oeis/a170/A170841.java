package irvine.oeis.a170;

import irvine.oeis.gf.DyadicTrinomialProduct;

/**
 * A170841 G.f.: Product_{k&gt;=0} (1 + 2x^(2^k-1) + 3x^(2^k)).
 * @author Gregory Morse
 */
public class A170841 extends DyadicTrinomialProduct {

  /** Construct the sequence. */
  public A170841() {
    super(0, 2, 3);
  }
}
