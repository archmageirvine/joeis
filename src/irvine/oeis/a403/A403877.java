package irvine.oeis.a403;

import irvine.oeis.gf.RogersRamanujanProduct;

/**
 * A403877 Expansion of G(x)*H(x^16), where G(x) = Product_{k&gt;=0} 1/((1 - x^(5*k+1))*(1 - x^(5*k+4))) and H(x) = Product_{k&gt;=0} 1/((1 - x^(5*k+2))*(1 - x^(5*k+3))) are the Rogers-Ramanujan functions.
 * @author Gregory Morse
 */
public class A403877 extends RogersRamanujanProduct {

  /** Construct the sequence. */
  public A403877() {
    super(0, 1, 1, 16, 2);
  }
}
