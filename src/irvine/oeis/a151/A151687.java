package irvine.oeis.a151;

import irvine.oeis.PrependSequence;
import irvine.oeis.gf.DyadicTrinomialProduct;

/**
 * A151687 G.f.: x + x^2 * Product_{n&gt;=0} (1 + x^(2^n-1) + x^(2^n)).
 * @author Gregory Morse
 */
public class A151687 extends PrependSequence {

  /** Construct the sequence. */
  public A151687() {
    super(new DyadicTrinomialProduct(0, 1, 1), 0, 1);
  }
}
