package irvine.oeis.a400;

import irvine.oeis.gf.GfSequence;

/**
 * A400077 Number of nonzero terms in 1 - Product_{uv} (1 - x_u*x_v) reduced modulo x_i^2 = x_i, where the product is over the edges uv of the ladder graph P_2 X P_n.
 * @author Gregory Morse
 */
public class A400077 extends GfSequence {

  /** Construct the sequence. */
  public A400077() {
    super(1, "x*(1+7*x-12*x^3)/((1-x)*(1-x-8*x^2-4*x^3+16*x^4))");
  }
}
