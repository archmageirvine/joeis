package irvine.oeis.a403;

import irvine.oeis.gf.RogersRamanujanProduct;

/**
 * A403886 Expansion of G(x)*G(x^14), where G(x) = Product_{k&gt;=0} 1/((1 - x^(5*k+1))*(1 - x^(5*k+4))) is the Rogers-Ramanujan function.
 * @author Gregory Morse
 */
public class A403886 extends RogersRamanujanProduct {

  /** Construct the sequence. */
  public A403886() {
    super(0, 1, 1, 14, 1);
  }
}
