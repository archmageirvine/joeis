package irvine.oeis.a170;

import irvine.oeis.gf.DyadicTrinomialProduct;

/**
 * A170851 G.f.: Product_{k&gt;=1} (1 + 3x^(2^k-1) + 3x^(2^k)).
 * @author Gregory Morse
 */
public class A170851 extends DyadicTrinomialProduct {

  /** Construct the sequence. */
  public A170851() {
    super(1, 3, 3);
  }
}
