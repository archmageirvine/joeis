package irvine.oeis.a403;

import irvine.oeis.gf.RogersRamanujanProduct;

/**
 * A403876 Expansion of G(x^16)*H(x), where G(x) = Product_{k&gt;=0} 1/((1 - x^(5*k+1))*(1 - x^(5*k+4))) and H(x) = Product_{k&gt;=0} 1/((1 - x^(5*k+2))*(1 - x^(5*k+3))) are the Rogers-Ramanujan functions.
 * @author Gregory Morse
 */
public class A403876 extends RogersRamanujanProduct {

  /** Construct the sequence. */
  public A403876() {
    super(0, 16, 1, 1, 2);
  }
}
