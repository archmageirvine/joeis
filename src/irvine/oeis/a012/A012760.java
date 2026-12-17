package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012760 Expansion of e.g.f. arcsinh(cosh(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012760 extends EgfSequence {

  /** Construct the sequence. */
  public A012760() {
    super(0, "asinh((cosh(x)*log(1+x)))");
  }
}
