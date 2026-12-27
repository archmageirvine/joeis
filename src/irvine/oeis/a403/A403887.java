package irvine.oeis.a403;

import irvine.oeis.gf.RogersRamanujanProduct;

/**
 * A403887 Expansion of H(x)*H(x^14), where H(x) = Product_{k&gt;=0} 1/((1 - x^(5*k+2))*(1 - x^(5*k+3))) is the Rogers-Ramanujan function.
 * @author Gregory Morse
 */
public class A403887 extends RogersRamanujanProduct {

  /** Construct the sequence. */
  public A403887() {
    super(0, 1, 2, 14, 2);
  }
}
