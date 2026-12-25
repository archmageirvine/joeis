package irvine.oeis.a403;

import irvine.oeis.gf.RogersRamanujanProduct;

/**
 * A403874 Expansion of G(x)*G(x^4), where G(x) = Product_{k&gt;=0} 1/((1 - x^(5*k+1))*(1 - x^(5*k+4))) is the Rogers-Ramanujan function.
 * @author Gregory Morse
 */
public class A403874 extends RogersRamanujanProduct {

  /** Construct the sequence. */
  public A403874() {
    super(0, 1, 1, 4, 1);
  }
}
