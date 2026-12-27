package irvine.oeis.a403;

import irvine.oeis.gf.GfSequence;

/**
 * A403891 Expansion of H(x)*H(x^24), where H(x) = Product_{k&gt;=0} 1/((1 - x^(5*k+2))*(1 - x^(5*k+3))) is the Rogers-Ramanujan function.
 * @author Sean A. Irvine
 */
public class A403891 extends GfSequence {

  /** Construct the sequence. */
  public A403891() {
    super(0, "A003106(x)*A003106(x^24)");
  }
}
