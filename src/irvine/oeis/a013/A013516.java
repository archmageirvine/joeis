package irvine.oeis.a013;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A013516 Denominators in the Taylor expansion exp(cosec(x)-cot(x))=1 + x/2 + x^2/8 + x^3/16 + 3*x^4/128 + 37*x^5/3840 + 59*x^6/15360 + ...
 * @author Sean A. Irvine
 */
public class A013516 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A013516() {
    super(0, "exp(tan(x/2))");
  }
}
