package irvine.oeis.a403;

import irvine.oeis.gf.GfSequence;

/**
 * A403895 Expansion of G(x)*H(x^36), where G(x) = Product_{k&gt;=0} 1/((1 - x^(5*k+1))*(1 - x^(5*k+4))) and H(x) = Product_{k&gt;=0} 1/((1 - x^(5*k+2))*(1 - x^(5*k+3))) are the Rogers-Ramanujan functions.
 * @author Sean A. Irvine
 */
public class A403895 extends GfSequence {

  /** Construct the sequence. */
  public A403895() {
    super(0, "A003114(x)*A003106(x^36)");
  }
}
