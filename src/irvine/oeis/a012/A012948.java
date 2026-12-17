package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012948 Expansion of e.g.f.: exp(tan(x)+arcsin(x))=1+2*x+4/2!*x^2+11/3!*x^3+40/4!*x^4+177/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012948 extends EgfSequence {

  /** Construct the sequence. */
  public A012948() {
    super(0, "exp((tan(x)+asin(x)))");
  }
}
