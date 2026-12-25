package irvine.oeis.a403;

import irvine.oeis.gf.RogersRamanujanProduct;

/**
 * A403879 Expansion of H(x)*H(x^9), where H(x) = Product_{k&gt;=0} 1/((1 - x^(5*k+2))*(1 - x^(5*k+3))) is the Rogers-Ramanujan function.
 * @author Gregory Morse
 */
public class A403879 extends RogersRamanujanProduct {

  /** Construct the sequence. */
  public A403879() {
    super(0, 1, 2, 9, 2);
  }
}
