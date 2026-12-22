package irvine.oeis.a403;

import irvine.oeis.gf.GfSequence;

/**
 * A403333 Sum over all spanning trees of the n-ladder graph P_n X K_2 of the total number of edges of the n tree paths joining the two ends of each rung.
 * @author Gregory Morse
 */
public class A403333 extends GfSequence {

  /** Construct the sequence. */
  public A403333() {
    super(1, "x*(1+4*x-x^2)/(1-4*x+x^2)^2");
  }
}
