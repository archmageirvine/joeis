package irvine.oeis.a403;

import irvine.oeis.gf.GfSequence;

/**
 * A403790 allocated for Eswar Chandra Pudur Vrushailapathi.
 * @author Sean A. Irvine
 */
public class A403790 extends GfSequence {

  /** Construct the sequence. */
  public A403790() {
    super(1, "x*(1 - 5*x^2 + 10*x^3 - 14*x^4 + 18*x^5 - 22*x^6 + 26*x^7 - 13*x^8)/(1 - x)^3");
  }
}
