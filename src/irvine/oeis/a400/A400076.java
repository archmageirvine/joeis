package irvine.oeis.a400;

import irvine.oeis.gf.GfSequence;

/**
 * A400076 Number of nonzero terms in 1 - Product_{uv} (1 - x_u*x_v) reduced modulo x_i^2 = x_i, where the product is over the edges uv of the cycle graph C_n.
 * @author Gregory Morse
 */
public class A400076 extends GfSequence {

  /** Construct the sequence. */
  public A400076() {
    super(3, "x^3*(4+5*x+2*x^2-x^3-2*x^4-2*x^5)/((1-x-2*x^3)*(1-x^3))");
  }
}
