package irvine.oeis.a401;

import irvine.oeis.gf.GfSequence;

/**
 * A401313 Generalized hyperdodecahedral numbers: k*(261*k^3 - 504*k^2 + 283*k - 38)/2, k = 0, +-1, +-2, +-3, ...
 * @author Gregory Morse
 */
public class A401313 extends GfSequence {

  /** Construct the sequence. */
  public A401313() {
    super(0, "x*(1+542*x+53*x^2+1940*x^3+53*x^4+542*x^5+x^6)/((1-x)^5*(1+x)^4)");
  }
}
