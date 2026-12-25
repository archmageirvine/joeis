package irvine.oeis.a403;

import irvine.oeis.gf.RogersRamanujanProduct;

/**
 * A403880 Expansion of G(x^2)*G(x^3), where G(x) = Product_{k&gt;=0} 1/((1 - x^(5*k+1))*(1 - x^(5*k+4))) is the Rogers-Ramanujan function.
 * @author Gregory Morse
 */
public class A403880 extends RogersRamanujanProduct {

  /** Construct the sequence. */
  public A403880() {
    super(0, 2, 1, 3, 1);
  }
}
