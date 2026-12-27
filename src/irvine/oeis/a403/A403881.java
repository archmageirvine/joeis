package irvine.oeis.a403;

import irvine.oeis.gf.RogersRamanujanProduct;

/**
 * A403881 Expansion of H(x^2)*H(x^3), where H(x) = Product_{k&gt;=0} 1/((1 - x^(5*k+2))*(1 - x^(5*k+3))) is the Rogers-Ramanujan function.
 * @author Gregory Morse
 */
public class A403881 extends RogersRamanujanProduct {

  /** Construct the sequence. */
  public A403881() {
    super(0, 2, 2, 3, 2);
  }
}
