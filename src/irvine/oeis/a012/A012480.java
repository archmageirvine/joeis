package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012480 Expansion of e.g.f.: exp(cos(x)*arcsin(x))=1+x+1/2!*x^2-1/3!*x^3-7/4!*x^4-15/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012480 extends EgfSequence {

  /** Construct the sequence. */
  public A012480() {
    super(0, "exp((cos(x)*asin(x)))");
  }
}
