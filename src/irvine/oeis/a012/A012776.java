package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012776 Expansion of e.g.f. arcsinh(sec(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012776 extends EgfSequence {

  /** Construct the sequence. */
  public A012776() {
    super(0, "asinh((sec(x)*log(1+x)))");
  }
}
