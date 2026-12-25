package irvine.oeis.a403;

import irvine.oeis.gf.RogersRamanujanProduct;

/**
 * A403875 Expansion of H(x)*H(x^4), where H(x) = Product_{k&gt;=0} 1/((1 - x^(5*k+2))*(1 - x^(5*k+3))) is the Rogers-Ramanujan function.
 * @author Gregory Morse
 */
public class A403875 extends RogersRamanujanProduct {

  /** Construct the sequence. */
  public A403875() {
    super(0, 1, 2, 4, 2);
  }
}
