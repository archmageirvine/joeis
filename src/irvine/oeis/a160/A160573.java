package irvine.oeis.a160;

import irvine.oeis.gf.DyadicTrinomialProduct;

/**
 * A160573 G.f.: Product_{k &gt;= 0} (1 + x^(2^k-1) + x^(2^k)).
 * @author Gregory Morse
 */
public class A160573 extends DyadicTrinomialProduct {

  /** Construct the sequence. */
  public A160573() {
    super(0, 1, 1);
  }
}
